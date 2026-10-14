package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallBatchRules {
    private CapitalCallBatchRules() {}

    public static CapitalCallBatchValidator defaultCapitalCallBatchValidator() {
        return new CapitalCallBatchValidator(
                new ArrayList<>(List.of(
                        new CapitalCallBatchInterestRateRangeRule(4.2, 2109.9),
                        new CapitalCallBatchTitleLengthRule(120),
                        new CapitalCallBatchQuantityRangeRule(16, 1000),
                        new CapitalCallBatchRequiredTitleRule("capital call batch needs an entry"),
                        new CapitalCallBatchRequiredCodeRule("capital call batch needs an entry"),
                        new CapitalCallBatchAllowedTitleRule(new ArrayList<>(List.of("weighted", "tiered"))))));
    }
}
