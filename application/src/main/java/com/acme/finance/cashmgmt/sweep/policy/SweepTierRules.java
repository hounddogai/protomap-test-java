package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public final class SweepTierRules {
    private SweepTierRules() {}

    public static SweepTierValidator defaultSweepTierValidator() {
        return new SweepTierValidator(
                new ArrayList<>(List.of(
                        new SweepTierMaximumRangeRule(2.8, 1850.4),
                        new SweepTierCodePrefixRule("Q"),
                        new SweepTierSegmentLengthRule(16),
                        new SweepTierRequiredLabelRule("sweep tier needs this field"),
                        new SweepTierRequiredCodeRule("sweep tier needs an entry"),
                        new SweepTierAllowedSegmentRule(new ArrayList<>(List.of("adaptive"))))));
    }
}
