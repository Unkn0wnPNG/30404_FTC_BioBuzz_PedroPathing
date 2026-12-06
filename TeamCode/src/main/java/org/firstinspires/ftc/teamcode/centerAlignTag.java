import com.qualcomm.robot.core.eventloop.opmode.Opmode;
import com.qual.comm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.aprilTagWebcam;




@mainTeleOp.Tag
public class centerAlignTag extends OpMode {
    private final aprilTagWebcam aprilTagWebcam = new aprilTagWebcam();
private final MechanumDrive drive = new MechanumDrive();

    // -----------------------PD controller for aligning------------------------------------
    double Kp = 0.002; // Proportional gain
    double error = 0;
    double lastError = 0;
    double goalX = 0; // Desired X position (center of the camera view) or offset
    double angleTolerance = 0.4; // Tolerance for angle alignment
    double kD= 0.001; // Derivative gain
    double curTime = 0;
    double lastTime = 0;
    // ---------------------Driving setup---------------------------------------
    
    @Override
    public void init(){
        aprilTagWebcam.init(hardwareMap, telemetry);
        drive.init(hardwareMap, telemetry);
    
    }
    
    @Override
    public void loop(){
    
    }
}