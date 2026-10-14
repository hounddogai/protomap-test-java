package com.acme.finance.fpna.allocation.bundle;

public final class WeightedAllocationSchedules {
    private WeightedAllocationSchedules() {}

    /** Starts a weighted allocation schedule in status requested. */
    public static WeightedAllocationSchedule newWeightedAllocationSchedule(String code, String name) {
        return new WeightedAllocationSchedule(
                code,
                name,
                "",
                0,
                "",
                0,
                "",
                0.0,
                0,
                WeightedAllocationScheduleStatus.REQUESTED);
    }
}
