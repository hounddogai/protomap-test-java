package com.acme.finance.investor.distribution.slot;

public final class DistributionSchedules {
    private DistributionSchedules() {}

    /** Starts a distribution schedule in status planned. */
    public static DistributionSchedule newDistributionSchedule(String code, String name) {
        return new DistributionSchedule(code, name, 0.0, 0, "", DistributionScheduleStatus.PLANNED);
    }
}
