package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.ArrayList;

public final class StrictSweepCycles {
    private StrictSweepCycles() {}

    /** Starts a strict sweep cycle in status open. */
    public static StrictSweepCycle newStrictSweepCycle(String code, String title) {
        return new StrictSweepCycle(
                code,
                title,
                false,
                new ArrayList<>(),
                "",
                "",
                "",
                "",
                false,
                0,
                "",
                StrictSweepCycleStatus.OPEN);
    }
}
