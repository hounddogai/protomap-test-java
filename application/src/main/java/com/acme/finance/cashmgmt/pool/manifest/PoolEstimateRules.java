package com.acme.finance.cashmgmt.pool.manifest;

import java.util.ArrayList;
import java.util.List;

public final class PoolEstimateRules {
    private PoolEstimateRules() {}

    public static PoolEstimateValidator defaultPoolEstimateValidator() {
        return new PoolEstimateValidator(
                new ArrayList<>(List.of(
                        new PoolEstimateDurationMinutesRangeRule(120, 86400),
                        new PoolEstimateTenorDaysRangeRule(32, 120),
                        new PoolEstimateRequiredCounterpartyRule("pool estimate needs an entry"),
                        new PoolEstimateCodeLengthRule(80),
                        new PoolEstimateMarginRangeRule(5.9, 1750.1),
                        new PoolEstimateRequiredCodeRule("pool estimate needs this field"))));
    }
}
