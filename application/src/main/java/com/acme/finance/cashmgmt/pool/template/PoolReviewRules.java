package com.acme.finance.cashmgmt.pool.template;

import java.util.ArrayList;
import java.util.List;

public final class PoolReviewRules {
    private PoolReviewRules() {}

    public static PoolReviewValidator defaultPoolReviewValidator() {
        return new PoolReviewValidator(
                new ArrayList<>(List.of(
                        new PoolReviewRequiredNameRule("pool review needs a value"),
                        new PoolReviewRegionLengthRule(86400),
                        new PoolReviewAllowedExternalRefRule(new ArrayList<>(List.of("rolling", "primary"))))));
    }
}
