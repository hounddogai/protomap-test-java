package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.List;

public final class TieredSubmissionThresholdRules {
    private TieredSubmissionThresholdRules() {}

    public static TieredSubmissionThresholdValidator defaultTieredSubmissionThresholdValidator() {
        return new TieredSubmissionThresholdValidator(
                new ArrayList<>(List.of(
                        new TieredSubmissionThresholdRegionLengthRule(86400),
                        new TieredSubmissionThresholdRequiredUnitRule("tiered submission threshold needs a value"),
                        new TieredSubmissionThresholdLimitRangeRule(32, 3600))));
    }
}
