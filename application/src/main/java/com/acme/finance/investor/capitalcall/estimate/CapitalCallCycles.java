package com.acme.finance.investor.capitalcall.estimate;

public final class CapitalCallCycles {
    private CapitalCallCycles() {}

    /** Starts a capital call cycle in status created. */
    public static CapitalCallCycle newCapitalCallCycle(String code, String name) {
        return new CapitalCallCycle(code, name, "", "", 0.0, CapitalCallCycleStatus.CREATED);
    }
}
