package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;

public final class LegacyDistributionEstimates {
    private LegacyDistributionEstimates() {}

    /** Starts a legacy distribution estimate in status created. */
    public static LegacyDistributionEstimate newLegacyDistributionEstimate(String code, String name) {
        return new LegacyDistributionEstimate(
                code,
                name,
                0.0,
                "",
                "",
                "",
                "",
                new ArrayList<>(),
                "",
                0.0,
                LegacyDistributionEstimateStatus.CREATED);
    }
}
