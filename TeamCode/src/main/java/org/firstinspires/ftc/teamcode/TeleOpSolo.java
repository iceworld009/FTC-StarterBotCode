package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp(name = "TeleOp Solo")
public class TeleOpSolo extends LinearOpMode {

    private DcMotor leftDrive, rightDrive, intakeMotor, shooterMotor;
    private CRServo intakeServoL, intakeServoR, helixServo;

    @Override
    public void runOpMode() {
        leftDrive = hardwareMap.get(DcMotor.class, "LD");
        rightDrive = hardwareMap.get(DcMotor.class, "RD");
        intakeMotor = hardwareMap.get(DcMotor.class, "IM");
        shooterMotor = hardwareMap.get(DcMotor.class, "SH");
        intakeServoL = hardwareMap.get(CRServo.class, "IL");
        intakeServoR = hardwareMap.get(CRServo.class, "IR");
        helixServo = hardwareMap.get(CRServo.class, "EL");

        // adjust
        leftDrive.setDirection(DcMotor.Direction.REVERSE);
        rightDrive.setDirection(DcMotor.Direction.FORWARD);
        intakeServoR.setDirection(CRServo.Direction.REVERSE);
        intakeServoL.setDirection(CRServo.Direction.FORWARD);
        helixServo.setDirection(CRServo.Direction.FORWARD);

        leftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shooterMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shooterMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()) {
            double drive = gamepad1.left_stick_y;
            double turn = -gamepad1.right_stick_x;

            double leftPower = drive + turn;
            double rightPower = drive - turn;


            double max = Math.max(1.0, Math.max(Math.abs(leftPower), Math.abs(rightPower)));
            leftDrive.setPower(leftPower / max);
            rightDrive.setPower(rightPower / max);


            if (gamepad1.right_trigger > 0.1) {
                intakeMotor.setPower(1.0);
                intakeServoL.setPower(1.0);
                intakeServoR.setPower(1.0);
            } else if (gamepad1.left_trigger > 0.1) {
                intakeMotor.setPower(-1.0);
                intakeServoL.setPower(-1.0);
                intakeServoR.setPower(-1.0);
            } else {
                intakeMotor.setPower(0);
                intakeServoL.setPower(0);
                intakeServoR.setPower(0);
            }

            if (gamepad1.b) {          // O (cerc)
                helixServo.setPower(1.0);
            } else if (gamepad1.y) {   // triunghi
                helixServo.setPower(-1.0);
            }
            telemetry.clear();
            telemetry.addData("left", leftDrive.getPower());
            telemetry.addData("right", rightDrive.getPower());
            telemetry.update();
        }
    }
}