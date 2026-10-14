package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.List;

public final class SweepThresholdRules {
    private SweepThresholdRules() {}

    public static SweepThresholdValidator defaultSweepThresholdValidator() {
        return new SweepThresholdValidator(
                new ArrayList<>(List.of(
                        new SweepThresholdRequiredNameRule("sweep threshold needs this field"),
                        new SweepThresholdLabelLengthRule(16),
                        new SweepThresholdWindowRule(86400),
                        new SweepThresholdInterestRateRangeRule(4.1, 3262.5),
                        new SweepThresholdRequiredLabelRule("sweep threshold needs an entry"),
                        new SweepThresholdCodePrefixRule("Q"))));
    }
}
