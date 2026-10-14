package com.acme.finance.leasing.amortization.exception;

import java.util.ArrayList;
import java.util.List;

public final class LenientAmortizationSummaryRules {
    private LenientAmortizationSummaryRules() {}

    public static LenientAmortizationSummaryValidator defaultLenientAmortizationSummaryValidator() {
        return new LenientAmortizationSummaryValidator(
                new ArrayList<>(List.of(
                        new LenientAmortizationSummaryRevisionRangeRule(255, 86400),
                        new LenientAmortizationSummaryRequiredTitleRule("lenient amortization summary needs this field"),
                        new LenientAmortizationSummaryCodeLengthRule(1000),
                        new LenientAmortizationSummaryRequiredCodeRule("lenient amortization summary needs an entry"),
                        new LenientAmortizationSummaryMinimumRangeRule(7.0, 960.8))));
    }
}
