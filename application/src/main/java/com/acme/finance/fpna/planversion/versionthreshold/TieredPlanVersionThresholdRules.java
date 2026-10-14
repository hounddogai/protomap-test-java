package com.acme.finance.fpna.planversion.versionthreshold;

import java.util.ArrayList;
import java.util.List;

public final class TieredPlanVersionThresholdRules {
    private TieredPlanVersionThresholdRules() {}

    public static TieredPlanVersionThresholdValidator defaultTieredPlanVersionThresholdValidator() {
        return new TieredPlanVersionThresholdValidator(
                new ArrayList<>(List.of(
                        new TieredPlanVersionThresholdCodeLengthRule(16),
                        new TieredPlanVersionThresholdTitleLengthRule(255),
                        new TieredPlanVersionThresholdRequiredPhoneRule("tiered plan version threshold needs this field"),
                        new TieredPlanVersionThresholdAllowedDescriptionRule(
                                new ArrayList<>(List.of("batched", "capped", "strict"))))));
    }
}
