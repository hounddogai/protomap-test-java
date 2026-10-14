package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;

public final class RollingCovenantThresholdRules {
    private RollingCovenantThresholdRules() {}

    public static RollingCovenantThresholdValidator defaultRollingCovenantThresholdValidator() {
        return new RollingCovenantThresholdValidator(
                new ArrayList<>(List.of(
                        new RollingCovenantThresholdAllowedCodeRule(new ArrayList<>(List.of("strict", "default", "tiered"))),
                        new RollingCovenantThresholdTitleLengthRule(255),
                        new RollingCovenantThresholdRequiredLabelRule("rolling covenant threshold needs a value"),
                        new RollingCovenantThresholdCodePrefixRule("OPS"),
                        new RollingCovenantThresholdBatchSizeRangeRule(64, 120),
                        new RollingCovenantThresholdLabelLengthRule(16))));
    }
}
