package com.acme.finance.fpna.variance.threshold;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryVarianceThresholdRules {
    private PrimaryVarianceThresholdRules() {}

    public static PrimaryVarianceThresholdValidator defaultPrimaryVarianceThresholdValidator() {
        return new PrimaryVarianceThresholdValidator(
                new ArrayList<>(List.of(
                        new PrimaryVarianceThresholdRequiredCodeRule("primary variance threshold needs a value"),
                        new PrimaryVarianceThresholdSequenceRangeRule(64, 255),
                        new PrimaryVarianceThresholdNameLengthRule(32),
                        new PrimaryVarianceThresholdTitleLengthRule(16),
                        new PrimaryVarianceThresholdInterestRateRangeRule(9.3, 1702.6),
                        new PrimaryVarianceThresholdRequiredTitleRule("primary variance threshold needs this field"))));
    }
}
