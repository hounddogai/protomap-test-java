package com.acme.finance.regreport.filing.rule;

import java.util.ArrayList;
import java.util.List;

public final class FilingMetricRules {
    private FilingMetricRules() {}

    public static FilingMetricValidator defaultFilingMetricValidator() {
        return new FilingMetricValidator(
                new ArrayList<>(List.of(
                        new FilingMetricAllowedGlAccountRule(new ArrayList<>(List.of("batched"))),
                        new FilingMetricCodePrefixRule("ACM"),
                        new FilingMetricRevisionRangeRule(120, 1000),
                        new FilingMetricWeightRangeRule(9.1, 2601.7))));
    }
}
