package com.acme.finance.credit.exposure.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ExposureThresholdRules {
    private ExposureThresholdRules() {}

    public static ExposureThresholdValidator defaultExposureThresholdValidator() {
        return new ExposureThresholdValidator(
                new ArrayList<>(List.of(
                        new ExposureThresholdExpiresAtRangeRule(16, 3600),
                        new ExposureThresholdCodePrefixRule("ACM"),
                        new ExposureThresholdCapacityRangeRule(1000, 1000),
                        new ExposureThresholdRequiredCodeRule("exposure threshold needs an entry"),
                        new ExposureThresholdAllowedReviewerRule(new ArrayList<>(List.of("batched", "primary"))),
                        new ExposureThresholdReviewerLengthRule(3600))));
    }
}
