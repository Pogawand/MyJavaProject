 interface EcoDevice {
      void enablePowerSaving();
      void disablePowerSaving();

      static void emergencyOverride() {
          System.out.println("[EMERGENCY] City-wide override activated. All devices reverting to safe state.");
      }
  }

  abstract class UrbanUtility {
      protected String serialNumber;
      protected double powerRating;

      UrbanUtility(String serialNumber, double powerRating) {
          this.serialNumber = serialNumber;
          this.powerRating  = powerRating;
          System.out.println("[INIT] Device registered → Serial: " + serialNumber
                             + " | Power Rating: " + powerRating + "W");
      }

      abstract void operate();
  }

  class SmartStreetlightGrid extends UrbanUtility implements EcoDevice {

      private int     brightnessLevel;
      private boolean isPowerSavingOn;

      SmartStreetlightGrid() {
          this("SLG-DEFAULT-001", 5000.0, 80);
          System.out.println("[FACTORY] Default settings applied to grid.");
      }

      SmartStreetlightGrid(String serialNumber, double powerRating, int brightnessLevel) {
          super(serialNumber, powerRating);
          this.brightnessLevel = brightnessLevel;
          this.isPowerSavingOn  = false;
      }

      @Override
      void operate() {
          String mode = isPowerSavingOn ? "ECO MODE" : "NORMAL MODE";
          System.out.println("[OPERATE] Grid " + serialNumber
                             + " running at brightness " + brightnessLevel
                             + "% | " + mode
                             + " | Draw: " + currentDraw() + "W");
      }

      @Override
      public void enablePowerSaving() {
          isPowerSavingOn = true;
          brightnessLevel = 40;
          System.out.println("[ECO ON]  Grid " + serialNumber
                             + " → brightness dropped to " + brightnessLevel + "%");
      }

      @Override
      public void disablePowerSaving() {
          isPowerSavingOn = false;
          brightnessLevel = 80;
          System.out.println("[ECO OFF] Grid " + serialNumber
                             + " → brightness restored to " + brightnessLevel + "%");
      }

      void scalePower(int delta) {
          int before      = brightnessLevel;
          brightnessLevel = Math.max(0, Math.min(100, brightnessLevel + delta));
          System.out.println("[SCALE]   Grid " + serialNumber
                             + " brightness: " + before + "% → " + brightnessLevel + "%");
      }

      private double currentDraw() {
          return (powerRating * brightnessLevel) / 100.0;
      }
  }

  public class Main {

      public static void main(String[] args) {

          System.out.println("=== GREEN CITY INFRASTRUCTURE BOOT ===\n");

          SmartStreetlightGrid grid1 = new SmartStreetlightGrid();
          System.out.println();

          grid1.operate();
          System.out.println();

          grid1.enablePowerSaving();
          grid1.operate();
          System.out.println();

          grid1.scalePower(-20);
          grid1.scalePower(+90);
          System.out.println();

          grid1.disablePowerSaving();
          System.out.println();

          EcoDevice.emergencyOverride();
          System.out.println();

          System.out.println("--- Deploying second grid ---");
          SmartStreetlightGrid grid2 = new SmartStreetlightGrid("SLG-ZONE-7", 8000.0, 60);
          grid2.operate();

          System.out.println("\n=== SYSTEM ONLINE ===");
      }
  }
