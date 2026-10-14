package com.acme.finance.closeops.consolidation.segment;

public final class AdaptiveConsolidationEstimates {
    private AdaptiveConsolidationEstimates() {}

    /** Starts a adaptive consolidation estimate in status draft. */
    public static AdaptiveConsolidationEstimate newAdaptiveConsolidationEstimate(String code, String title) {
        return new AdaptiveConsolidationEstimate(
                code,
                title,
                "",
                0.0,
                "",
                0,
                "",
                AdaptiveConsolidationEstimateStatus.DRAFT);
    }
}
