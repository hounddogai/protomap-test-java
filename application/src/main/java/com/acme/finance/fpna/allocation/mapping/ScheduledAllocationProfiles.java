package com.acme.finance.fpna.allocation.mapping;

public final class ScheduledAllocationProfiles {
    private ScheduledAllocationProfiles() {}

    /** Starts a scheduled allocation profile in status open. */
    public static ScheduledAllocationProfile newScheduledAllocationProfile(String code, String label) {
        return new ScheduledAllocationProfile(
                code,
                label,
                "",
                "",
                0.0,
                "",
                0.0,
                0.0,
                ScheduledAllocationProfileStatus.OPEN);
    }
}
