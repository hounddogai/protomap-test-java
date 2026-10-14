package com.acme.finance.regreport.filing.estimate;

import java.util.HashMap;

public final class SeasonalFilingReservations {
    private SeasonalFilingReservations() {}

    /** Starts a seasonal filing reservation in status open. */
    public static SeasonalFilingReservation newSeasonalFilingReservation(String code, String label) {
        return new SeasonalFilingReservation(
                code,
                label,
                "",
                "",
                "",
                0,
                0.0,
                0,
                "",
                new HashMap<>(),
                SeasonalFilingReservationStatus.OPEN);
    }
}
