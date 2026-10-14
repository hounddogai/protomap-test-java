package com.acme.finance.credit.limitbreach.estimate;

public final class StrictLimitBreachEstimates {
    private StrictLimitBreachEstimates() {}

    /** Starts a strict limit breach estimate in status open. */
    public static StrictLimitBreachEstimate newStrictLimitBreachEstimate(String code, String title) {
        return new StrictLimitBreachEstimate(
                code,
                title,
                0.0,
                0.0,
                "",
                0,
                "",
                "",
                0,
                0,
                "",
                StrictLimitBreachEstimateStatus.OPEN);
    }
}
