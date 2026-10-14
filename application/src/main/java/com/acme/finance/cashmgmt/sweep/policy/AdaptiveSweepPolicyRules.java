package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveSweepPolicyRules {
    private AdaptiveSweepPolicyRules() {}

    public static AdaptiveSweepPolicyValidator defaultAdaptiveSweepPolicyValidator() {
        return new AdaptiveSweepPolicyValidator(
                new ArrayList<>(List.of(
                        new AdaptiveSweepPolicyCodeLengthRule(120),
                        new AdaptiveSweepPolicyLimitRangeRule(120, 86400),
                        new AdaptiveSweepPolicyRequiredLabelRule("adaptive sweep policy needs a value"))));
    }
}
