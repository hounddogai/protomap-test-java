package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledVarianceThresholdRules {
    private ScheduledVarianceThresholdRules() {}

    public static ScheduledVarianceThresholdValidator defaultScheduledVarianceThresholdValidator() {
        return new ScheduledVarianceThresholdValidator(
                new ArrayList<>(List.of(
                        new ScheduledVarianceThresholdRequiredEntityCodeRule("scheduled variance threshold needs this field"),
                        new ScheduledVarianceThresholdDescriptionLengthRule(32),
                        new ScheduledVarianceThresholdEntityCodeLengthRule(120),
                        new ScheduledVarianceThresholdRequiredDescriptionRule("scheduled variance threshold needs an entry"),
                        new ScheduledVarianceThresholdMaximumRangeRule(8.9, 4561.8),
                        new ScheduledVarianceThresholdLabelLengthRule(1000))));
    }
}
