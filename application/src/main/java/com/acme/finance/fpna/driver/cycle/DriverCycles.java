package com.acme.finance.fpna.driver.cycle;

public final class DriverCycles {
    private DriverCycles() {}

    /** Starts a driver cycle in status requested. */
    public static DriverCycle newDriverCycle(String code, String label) {
        return new DriverCycle(code, label, false, "", 0, 0, "", false, 0.0, DriverCycleStatus.REQUESTED);
    }
}
