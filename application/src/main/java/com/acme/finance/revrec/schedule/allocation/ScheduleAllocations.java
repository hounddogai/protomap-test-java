package com.acme.finance.revrec.schedule.allocation;

public final class ScheduleAllocations {
    private ScheduleAllocations() {}

    /** Starts a schedule allocation in status proposed. */
    public static ScheduleAllocation newScheduleAllocation(String code, String label) {
        return new ScheduleAllocation(
                code,
                label,
                "",
                0.0,
                "",
                "",
                "",
                0.0,
                "",
                0.0,
                ScheduleAllocationStatus.PROPOSED);
    }
}
