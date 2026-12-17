// package org.firstinspires.ftc.teamcode;

// import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;

// import com.qualcomm.robotcore.eventloop.opmode.OpMode;
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.hardware.DcMotorEx;
// import com.qualcomm.robotcore.hardware.IMU;
// import com.qualcomm.robotcore.hardware.PIDFCoefficients;

// import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

// @TeleOp(name = "AprilTag Yaw Align", group = "Robot")

// public class aprilTagYawAlign extends OpMode {

//     // Drive motors
//     DcMotorEx frontLeftMotor;
//     DcMotorEx frontRightMotor;
//     DcMotorEx backLeftMotor;
//     DcMotorEx backRightMotor;

//     // IMU
//     IMU imu;

//     // AprilTag yaw class
//     returnYaw tagYaw;

//     // Drive settings
//     double driveMaxVelocity = 2240.0;

//     // Alignment settings
//     private static final double YAW_TOLERANCE = 1.5;

//     private static final double TURN_GAIN = 0.012;
//     private static final double MAX_TURN = 0.18;
//     private static final double MIN_TURN = 0.06;

//     // Alignment state
//     boolean alignmentActive = false;

//     @Override
//     public void init() {

//         // Initialize drive motors
//         frontLeftMotor = hardwareMap.get(DcMotorEx.class, "frontLeft");
//         frontRightMotor = hardwareMap.get(DcMotorEx.class, "frontRight");
//         backLeftMotor = hardwareMap.get(DcMotorEx.class, "backLeft");
//         backRightMotor = hardwareMap.get(DcMotorEx.class, "backRight");

//         // Motor modes
//         frontLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//         frontRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//         backLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//         backRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

//         // Motor directions (from MainTeleOpTest)
//         frontLeftMotor.setDirection(DcMotorEx.Direction.FORWARD);
//         frontRightMotor.setDirection(DcMotorEx.Direction.FORWARD);
//         backLeftMotor.setDirection(DcMotorEx.Direction.FORWARD);
//         backRightMotor.setDirection(DcMotorEx.Direction.REVERSE);

//         // PIDF coefficients
//         PIDFCoefficients frontLeftPIDF =
//                 new PIDFCoefficients(8.18, 0, 0, 11.48);

//         PIDFCoefficients frontRightPIDF =
//                 new PIDFCoefficients(8.18, 0, 0, 11.68);

//         PIDFCoefficients backLeftPIDF =
//                 new PIDFCoefficients(8.18, 0, 0, 12.09);

//         PIDFCoefficients backRightPIDF =
//                 new PIDFCoefficients(8.18, 0, 0, 11.48);

//         frontLeftMotor.setPIDFCoefficients(
//                 DcMotor.RunMode.RUN_USING_ENCODER, frontLeftPIDF);

//         frontRightMotor.setPIDFCoefficients(
//                 DcMotor.RunMode.RUN_USING_ENCODER, frontRightPIDF);

//         backLeftMotor.setPIDFCoefficients(
//                 DcMotor.RunMode.RUN_USING_ENCODER, backLeftPIDF);

//         backRightMotor.setPIDFCoefficients(
//                 DcMotor.RunMode.RUN_USING_ENCODER, backRightPIDF);

//         // Brake when motors stop
//         frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


//         // Initialize IMU (from MainTeleOpTest)
//         imu = hardwareMap.get(IMU.class, "imu");

//         RevHubOrientationOnRobot.LogoFacingDirection logoDirection =
//                 RevHubOrientationOnRobot.LogoFacingDirection.UP;

//         RevHubOrientationOnRobot.UsbFacingDirection usbDirection =
//                 RevHubOrientationOnRobot.UsbFacingDirection.LEFT;

//         RevHubOrientationOnRobot orientationOnRobot =
//                 new RevHubOrientationOnRobot(logoDirection, usbDirection);

//         imu.initialize(new IMU.Parameters(orientationOnRobot));

//         imu.resetYaw();


//         // Initialize AprilTag detection
//         tagYaw = new returnYaw(hardwareMap, telemetry);

//         telemetry.addLine("AprilTag Yaw Alignment Initialized");
//         telemetry.addLine("Press X to begin alignment");
//         telemetry.update();
//     }


//     @Override
//     public void loop() {
        
//         tagYaw.getNames();

//         // Start alignment when X is pressed and turned off when it is
//         if (gamepad1.xWasPressed()) {
//             alignmentActive = !alignmentActive;
//         }

//         if (alignmentActive) {

//             // Get current AprilTag yaw
//             double yaw = tagYaw.getYaw();
            
//             telemetry.addData("AprilTag Yaw", yaw);


//             // Check whether a valid AprilTag is detected
//             if (Double.isNaN(yaw)) {

//                 stopDrive();

//                 telemetry.addLine("Waiting for AprilTag detection...");
//             }

//             // Check whether the robot has reached the desired yaw
//             else if (Math.abs(yaw) <= YAW_TOLERANCE) {

//                 stopDrive();

//                 alignmentActive = false;

//                 telemetry.addLine("ALIGNMENT COMPLETE");
//             }

//             else {

//                 // Calculate rotation direction and speed
//                 double rotate = -yaw * TURN_GAIN;

//                 // Limit maximum rotation speed
//                 rotate = Math.max(-MAX_TURN,
//                         Math.min(MAX_TURN, rotate));

//                 // Maintain minimum rotation speed
//                 if (Math.abs(rotate) < MIN_TURN) {

//                     rotate = Math.copySign(MIN_TURN, rotate);
//                 }

//                 // Rotate only; no forward or sideways movement
//                 driveFieldRelative(0, 0, rotate);

//                 telemetry.addData("Alignment", "Rotating");
//                 telemetry.addData("Rotation Command", rotate);
//             }
//         }

//         else {

//             stopDrive();

//             telemetry.addLine("Press X to align to AprilTag");
//         }

//         telemetry.addLine("Press B to cancel");

//         telemetry.update();
//     }


//     // Field-relative driving from MainTeleOpTest
//     private void driveFieldRelative(double forward, double right, double rotate) {

//         double theta = Math.atan2(forward, right);
//         double r = Math.hypot(right, forward);
//         theta = AngleUnit.normalizeRadians(
//                 theta - imu.getRobotYawPitchRollAngles()
//                         .getYaw(AngleUnit.RADIANS));

//         double newForward = r * Math.sin(theta);

//         double newRight = r * Math.cos(theta);

//         drive(newForward, newRight, rotate);
//     }


//     // Mecanum drive from MainTeleOpTest
//     public void drive(double forward, double right, double rotate) {

//         double frontLeftPower = forward + right + rotate;
//         double frontRightPower = forward - right - rotate;
//         double backRightPower = forward + right - rotate;
//         double backLeftPower = forward - right + rotate;

//         double maxPower = 1.0;

//         maxPower = Math.max(maxPower, Math.abs(frontLeftPower));
//         maxPower = Math.max(maxPower, Math.abs(frontRightPower));
//         maxPower = Math.max(maxPower, Math.abs(backRightPower));
//         maxPower = Math.max(maxPower, Math.abs(backLeftPower));

//         double frontLeftVelocity =
//                 driveMaxVelocity * (frontLeftPower / maxPower);

//         double frontRightVelocity =
//                 driveMaxVelocity * (frontRightPower / maxPower);

//         double backRightVelocity =
//                 driveMaxVelocity * (backRightPower / maxPower);

//         double backLeftVelocity =
//                 driveMaxVelocity * (backLeftPower / maxPower);

//         frontLeftMotor.setVelocity(frontLeftVelocity);
//         frontRightMotor.setVelocity(frontRightVelocity);
//         backRightMotor.setVelocity(backRightVelocity);
//         backLeftMotor.setVelocity(backLeftVelocity);
//     }


//     // Stop all four drive motors
//     private void stopDrive() {

//         drive(0, 0, 0);
//     }
// }
