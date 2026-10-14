package com.acme.finance.cashmgmt.sweep.cycle;

public final class TieredSweepCycles {
    private TieredSweepCycles() {}

    /** Starts a tiered sweep cycle in status draft. */
    public static TieredSweepCycle newTieredSweepCycle(String code, String name) {
        return new TieredSweepCycle(code, name, 0, "", 0, false, 0.0, TieredSweepCycleStatus.DRAFT);
    }
}
