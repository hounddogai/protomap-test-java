package com.acme.finance.credit.limitbreach.snapshot;

import java.util.HashMap;

public final class LimitBreachEstimates {
    private LimitBreachEstimates() {}

    /** Starts a limit breach estimate in status draft. */
    public static LimitBreachEstimate newLimitBreachEstimate(String code, String name) {
        return new LimitBreachEstimate(
                code,
                name,
                0.0,
                "",
                "",
                0,
                "",
                new HashMap<>(),
                "",
                0.0,
                0.0,
                LimitBreachEstimateStatus.DRAFT);
    }
}
