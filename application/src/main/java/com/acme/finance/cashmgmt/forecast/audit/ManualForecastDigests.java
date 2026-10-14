package com.acme.finance.cashmgmt.forecast.audit;

import java.util.ArrayList;

public final class ManualForecastDigests {
    private ManualForecastDigests() {}

    /** Starts a manual forecast digest in status open. */
    public static ManualForecastDigest newManualForecastDigest(String code, String title) {
        return new ManualForecastDigest(
                code,
                title,
                0,
                "",
                "",
                0,
                "",
                "",
                0,
                new ArrayList<>(),
                "",
                ManualForecastDigestStatus.OPEN);
    }
}
