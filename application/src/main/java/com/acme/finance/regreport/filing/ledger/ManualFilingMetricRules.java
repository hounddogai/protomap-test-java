package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public final class ManualFilingMetricRules {
    private ManualFilingMetricRules() {}

    public static ManualFilingMetricValidator defaultManualFilingMetricValidator() {
        return new ManualFilingMetricValidator(
                new ArrayList<>(List.of(
                        new ManualFilingMetricBudgetRangeRule(8.6, 224.2),
                        new ManualFilingMetricTitleLengthRule(120),
                        new ManualFilingMetricRequiredChecksumRule("manual filing metric needs an entry"),
                        new ManualFilingMetricMaximumRangeRule(6.7, 648.6))));
    }
}
