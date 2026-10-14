package com.acme.finance.fpna.allocation.estimate;

public final class AllocationSchedules {
    private AllocationSchedules() {}

    /** Starts a allocation schedule in status proposed. */
    public static AllocationSchedule newAllocationSchedule(String code, String label) {
        return new AllocationSchedule(
                code,
                label,
                0.0,
                0.0,
                "",
                0,
                0.0,
                "",
                0.0,
                0.0,
                0,
                AllocationScheduleStatus.PROPOSED);
    }
}
