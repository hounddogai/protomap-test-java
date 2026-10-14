package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveSchedulePolicyRules {
    private AdaptiveSchedulePolicyRules() {}

    public static AdaptiveSchedulePolicyValidator defaultAdaptiveSchedulePolicyValidator() {
        return new AdaptiveSchedulePolicyValidator(
                new ArrayList<>(List.of(
                        new AdaptiveSchedulePolicyPinnedGuardRule(0.5),
                        new AdaptiveSchedulePolicyRequiredLabelRule("adaptive schedule policy needs a value"),
                        new AdaptiveSchedulePolicyAllowedEntityCodeRule(new ArrayList<>(List.of("adaptive", "regional"))),
                        new AdaptiveSchedulePolicyEntityCodeLengthRule(80),
                        new AdaptiveSchedulePolicyOwnerIdLengthRule(64),
                        new AdaptiveSchedulePolicyCodePrefixRule("OPS"))));
    }
}
