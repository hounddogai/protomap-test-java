package com.acme.finance.taxops.filing.variance;

import java.util.HashMap;

public final class RollingFilingVariances {
    private RollingFilingVariances() {}

    /** Starts a rolling filing variance in status proposed. */
    public static RollingFilingVariance newRollingFilingVariance(String code, String label) {
        return new RollingFilingVariance(
                code,
                label,
                new HashMap<>(),
                0.0,
                0,
                "",
                "",
                "",
                RollingFilingVarianceStatus.PROPOSED);
    }
}
