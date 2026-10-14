package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallVarianceRules {
    private CapitalCallVarianceRules() {}

    public static CapitalCallVarianceValidator defaultCapitalCallVarianceValidator() {
        return new CapitalCallVarianceValidator(
                new ArrayList<>(List.of(
                        new CapitalCallVarianceStartsAtRangeRule(120, 120),
                        new CapitalCallVarianceScoreRangeRule(4.8, 78.3),
                        new CapitalCallVarianceTitleLengthRule(86400),
                        new CapitalCallVarianceCostRangeRule(9.0, 1805.5),
                        new CapitalCallVarianceCodePrefixRule("X"),
                        new CapitalCallVarianceLabelLengthRule(120))));
    }
}
