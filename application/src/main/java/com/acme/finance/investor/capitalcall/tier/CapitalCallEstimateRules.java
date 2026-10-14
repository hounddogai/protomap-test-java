package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallEstimateRules {
    private CapitalCallEstimateRules() {}

    public static CapitalCallEstimateValidator defaultCapitalCallEstimateValidator() {
        return new CapitalCallEstimateValidator(
                new ArrayList<>(List.of(
                        new CapitalCallEstimateEndsAtRangeRule(16, 32),
                        new CapitalCallEstimateRequiredCodeRule("capital call estimate needs this field"),
                        new CapitalCallEstimateCodeLengthRule(32))));
    }
}
