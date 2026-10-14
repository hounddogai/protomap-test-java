package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;

public final class WeightedFilingEstimates {
    private WeightedFilingEstimates() {}

    /** Starts a weighted filing estimate in status draft. */
    public static WeightedFilingEstimate newWeightedFilingEstimate(String code, String title) {
        return new WeightedFilingEstimate(
                code,
                title,
                0,
                0,
                false,
                "",
                0.0,
                0.0,
                new ArrayList<>(),
                false,
                "",
                WeightedFilingEstimateStatus.DRAFT);
    }
}
