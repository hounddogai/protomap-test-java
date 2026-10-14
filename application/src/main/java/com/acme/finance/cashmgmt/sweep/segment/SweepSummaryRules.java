package com.acme.finance.cashmgmt.sweep.segment;

import java.util.ArrayList;
import java.util.List;

public final class SweepSummaryRules {
    private SweepSummaryRules() {}

    public static SweepSummaryValidator defaultSweepSummaryValidator() {
        return new SweepSummaryValidator(
                new ArrayList<>(List.of(
                        new SweepSummarySummaryLengthRule(255),
                        new SweepSummaryRequiredCurrencyRule("sweep summary needs an entry"),
                        new SweepSummaryCodePrefixRule("OPS"),
                        new SweepSummaryWindowDaysRangeRule(32, 64))));
    }
}
