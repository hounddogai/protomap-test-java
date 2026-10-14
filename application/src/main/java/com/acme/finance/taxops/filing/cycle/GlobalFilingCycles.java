package com.acme.finance.taxops.filing.cycle;

public final class GlobalFilingCycles {
    private GlobalFilingCycles() {}

    /** Starts a global filing cycle in status idle. */
    public static GlobalFilingCycle newGlobalFilingCycle(String code, String name) {
        return new GlobalFilingCycle(code, name, 0.0, "", 0, 0, 0.0, GlobalFilingCycleStatus.IDLE);
    }
}
