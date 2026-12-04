package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name = "TeleOpTimer", group = "Autonomous")
public class SimpleAutoNoOdometry extends LinearOpMode {

    private DcMotor leftDrive, rightDrive, intakeMotor, shooterMotor;
    private CRServo intakeServoL, intakeServoR, helixServo;

    @Override
    public void runOpMode() {
        // Hardware Mapping
        leftDrive = hardwareMap.get(DcMotor.class, "LD");
        rightDrive = hardwareMap.get(DcMotor.class, "RD");
        intakeMotor = hardwareMap.get(DcMotor.class, "IM");
        shooterMotor = hardwareMap.get(DcMotor.class, "SH");
        intakeServoL = hardwareMap.get(CRServo.class, "IL");
        intakeServoR = hardwareMap.get(CRServo.class, "IR");
        helixServo = hardwareMap.get(CRServo.class, "EL");

        // Set Motor Directions & Brake Behavior
        leftDrive.setDirection(DcMotor.Direction.REVERSE);
        rightDrive.setDirection(DcMotor.Direction.FORWARD);
        intakeServoR.setDirection(CRServo.Direction.REVERSE);
        shooterMotor.setDirection(DcMotor.Direction.FORWARD);
        helixServo.setDirection(CRServo.Direction.FORWARD);

        leftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shooterMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shooterMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        telemetry.addData("Status", "Autonomous Initialized & Ready!");
        telemetry.addData("Instructions", "Press Play to execute auto routine.");
        telemetry.update();

        // Wait for Driver Station Start
        waitForStart();
        if (isStopRequested()) return;

        // Step 1: Drive Forward for 3 seconds
        telemetry.addData("Auto Step", "1/6: Driving Forward");
        telemetry.update();

        leftDrive.setPower(1.0);
        rightDrive.setPower(1.0);
        sleep(2000); // Drive for 2000ms

        // Stop Motors
        leftDrive.setPower(0);
        rightDrive.setPower(0);
        sleep(1000);

        // Step 2: Operate Intake for 2 seconds
        telemetry.addData("Auto Step", "2/6: Operating Intake");
        telemetry.update();

        intakeMotor.setPower(1.0);
        intakeServoL.setPower(1.0);
        intakeServoR.setPower(1.0);
        sleep(2000);

        // Stop Intake
        intakeMotor.setPower(0);
        intakeServoL.setPower(0);
        intakeServoR.setPower(0);
        sleep(500);

        // Step 3: Drive Backward for 1 seconds
        telemetry.addData("Auto Step", "3/6: Driving Backward");
        telemetry.update();

        leftDrive.setPower(-1.0);
        rightDrive.setPower(-1.0);
        sleep(1000);

        // Stop Motors
        leftDrive.setPower(0);
        rightDrive.setPower(0);
        sleep(500);

        // Step 3: Drive Backward for 1 seconds
        telemetry.addData("Auto Step", "4/7: Driving Forward");
        telemetry.update();

        leftDrive.setPower(1.0);
        rightDrive.setPower(1.0);
        sleep(1000);

        // Stop Motors
        leftDrive.setPower(0);
        rightDrive.setPower(0);
        sleep(500);

        // Step 4: Spin 360 degrees (left forward, right backward)
        telemetry.addData("Auto Step", "5/7: Spinning 360");
        telemetry.update();

        leftDrive.setPower(0.6);
        rightDrive.setPower(-0.6);
        sleep(1800); // AJUSTEAZA: timpul pentru un cerc complet depinde de robot

        // Stop Motors
        leftDrive.setPower(0);
        rightDrive.setPower(0);
        sleep(500);

        // Step 5: Shooter for 2 seconds
        telemetry.addData("Auto Step", "6/7: Shooter");
        telemetry.update();

        shooterMotor.setPower(1.0);
        sleep(2000);

        // Step 6: Helix for 3 seconds (shooter stays on)
        telemetry.addData("Auto Step", "7/7: Helix");
        telemetry.update();

        helixServo.setPower(1.0);
        sleep(500);

        // Stop Shooter & Helix
        helixServo.setPower(0);
        shooterMotor.setPower(0);

        telemetry.addData("Auto Step", "Complete!");
        telemetry.addData("Status", "Autonomous finished successfully");
        telemetry.update();

        // Hold finished state until OpMode is stopped
        while (opModeIsActive()) {
            idle();
        }
    }
}
