package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;

public final class TieredPlanVersionOverrideRules {
    private TieredPlanVersionOverrideRules() {}

    public static TieredPlanVersionOverrideValidator defaultTieredPlanVersionOverrideValidator() {
        return new TieredPlanVersionOverrideValidator(
                new ArrayList<>(List.of(
                        new TieredPlanVersionOverrideArchivedGuardRule(6.1),
                        new TieredPlanVersionOverrideTitleLengthRule(86400),
                        new TieredPlanVersionOverrideRequiredPhoneRule("tiered plan version override needs this field"),
                        new TieredPlanVersionOverrideCodePrefixRule("OPS"),
                        new TieredPlanVersionOverrideMaximumRangeRule(5.5, 2405.5),
                        new TieredPlanVersionOverrideLocaleLengthRule(1000))));
    }
}
