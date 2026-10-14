package com.acme.finance.investor.allocation.rule;

public final class AllocationSchedules {
    private AllocationSchedules() {}

    /** Starts a allocation schedule in status new. */
    public static AllocationSchedule newAllocationSchedule(String code, String label) {
        return new AllocationSchedule(code, label, "", 0.0, "", 0.0, "", 0, 0, AllocationScheduleStatus.NEW);
    }
}
