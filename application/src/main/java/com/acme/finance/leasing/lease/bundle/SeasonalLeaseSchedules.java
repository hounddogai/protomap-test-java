package com.acme.finance.leasing.lease.bundle;

public final class SeasonalLeaseSchedules {
    private SeasonalLeaseSchedules() {}

    /** Starts a seasonal lease schedule in status planned. */
    public static SeasonalLeaseSchedule newSeasonalLeaseSchedule(String code, String label) {
        return new SeasonalLeaseSchedule(
                code,
                label,
                0.0,
                "",
                false,
                0,
                0,
                "",
                0.0,
                SeasonalLeaseScheduleStatus.PLANNED);
    }
}
