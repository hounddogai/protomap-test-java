package com.acme.finance.investor.allocation.cycle;

public final class ScheduledAllocationCycles {
    private ScheduledAllocationCycles() {}

    /** Starts a scheduled allocation cycle in status draft. */
    public static ScheduledAllocationCycle newScheduledAllocationCycle(String code, String name) {
        return new ScheduledAllocationCycle(code, name, 0, "", "", "", ScheduledAllocationCycleStatus.DRAFT);
    }
}
