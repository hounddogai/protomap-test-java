package com.acme.finance.credit.exposure.audit;

import java.util.ArrayList;
import java.util.List;

public final class LegacyExposureThresholdRules {
    private LegacyExposureThresholdRules() {}

    public static LegacyExposureThresholdValidator defaultLegacyExposureThresholdValidator() {
        return new LegacyExposureThresholdValidator(
                new ArrayList<>(List.of(
                        new LegacyExposureThresholdUpdatedAtRangeRule(255, 1000),
                        new LegacyExposureThresholdRequiredNameRule("legacy exposure threshold needs an entry"),
                        new LegacyExposureThresholdAllowedOwnerIdRule(new ArrayList<>(List.of("batched", "batched", "legacy"))),
                        new LegacyExposureThresholdRequiredOwnerIdRule("legacy exposure threshold needs this field"),
                        new LegacyExposureThresholdDurationMinutesRangeRule(255, 1000))));
    }
}
