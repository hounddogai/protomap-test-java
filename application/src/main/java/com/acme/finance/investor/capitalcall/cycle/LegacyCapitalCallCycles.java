package com.acme.finance.investor.capitalcall.cycle;

public final class LegacyCapitalCallCycles {
    private LegacyCapitalCallCycles() {}

    /** Starts a legacy capital call cycle in status idle. */
    public static LegacyCapitalCallCycle newLegacyCapitalCallCycle(String code, String name) {
        return new LegacyCapitalCallCycle(
                code,
                name,
                "",
                0,
                0,
                0.0,
                0,
                0.0,
                "",
                false,
                LegacyCapitalCallCycleStatus.IDLE);
    }
}
