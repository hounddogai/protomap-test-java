package com.acme.finance.cashmgmt.sweep.profile;

import java.util.HashMap;

public final class SweepCycles {
    private SweepCycles() {}

    /** Starts a sweep cycle in status requested. */
    public static SweepCycle newSweepCycle(String code, String title) {
        return new SweepCycle(code, title, new HashMap<>(), "", false, 0, "", 0, "", "", 0, SweepCycleStatus.REQUESTED);
    }
}
