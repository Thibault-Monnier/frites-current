package opmodes.marceau;

import com.acmerobotics.dashboard.config.Config;
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import opmodes.GroupConstants;
import utils.TelemetryHandler;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.SerialNumber;
import com.qualcomm.robotcore.hardware.Gamepad;

@Config
@Configurable
@TeleOp(name = "Marceau's TeleOp", group = GroupConstants.MARCEAU_GROUP)
public class SimpleTeleOp extends OpMode {

    private DcMotor fl;
    private DcMotor fr;
    private DcMotor bl;
    private DcMotor br;
    public static double SPEED_COEFF = 1;

    @Override
    public void init() {
        TelemetryHandler.addLine("- Hello, I am SimpleTeleOp");
        fl = hardwareMap.get(DcMotor.class, "fl");
        fr = hardwareMap.get(DcMotor.class, "fr");
        bl = hardwareMap.get(DcMotor.class, "bl");
        br = hardwareMap.get(DcMotor.class, "br");
    }

    public void loop() {
        double motorPower = -gamepad1.left_stick_y;
        fl.setPower(motorPower * SPEED_COEFF);
        fr.setPower(motorPower * SPEED_COEFF);
        bl.setPower(motorPower * SPEED_COEFF);
        br.setPower(motorPower * SPEED_COEFF);

        double motorTurn = gamepad1.right_stick_x;
        fl.setPower(-motorTurn * SPEED_COEFF);
        fr.setPower(motorTurn * SPEED_COEFF);
        bl.setPower(-motorTurn * SPEED_COEFF);
        br.setPower(motorTurn * SPEED_COEFF);

        TelemetryHandler.addData("  ->Front Left :", fl.getPower());
        TelemetryHandler.addData("  ->Front Right :", fr.getPower());
        TelemetryHandler.addData("  ->Back Left :", bl.getPower());
        TelemetryHandler.addData("  ->Back Right :", br.getPower());
    }
}
