package com.acme.finance.credit.exposure.bundle;

public final class SeasonalExposureReservations {
    private SeasonalExposureReservations() {}

    /** Starts a seasonal exposure reservation in status open. */
    public static SeasonalExposureReservation newSeasonalExposureReservation(String code, String title) {
        return new SeasonalExposureReservation(
                code,
                title,
                "",
                0,
                0,
                0,
                "",
                "",
                "",
                "",
                SeasonalExposureReservationStatus.OPEN);
    }
}
