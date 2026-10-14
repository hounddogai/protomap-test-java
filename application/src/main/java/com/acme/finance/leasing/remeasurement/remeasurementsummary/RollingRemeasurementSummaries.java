package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.HashMap;

public final class RollingRemeasurementSummaries {
    private RollingRemeasurementSummaries() {}

    /** Starts a rolling remeasurement summary in status planned. */
    public static RollingRemeasurementSummary newRollingRemeasurementSummary(String code, String title) {
        return new RollingRemeasurementSummary(
                code,
                title,
                0.0,
                0.0,
                0,
                0,
                0,
                "",
                "",
                0,
                new HashMap<>(),
                RollingRemeasurementSummaryStatus.PLANNED);
    }
}
