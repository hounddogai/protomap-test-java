package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.List;

public final class FallbackRenewalPolicyRules {
    private FallbackRenewalPolicyRules() {}

    public static FallbackRenewalPolicyValidator defaultFallbackRenewalPolicyValidator() {
        return new FallbackRenewalPolicyValidator(
                new ArrayList<>(List.of(
                        new FallbackRenewalPolicyTimezoneLengthRule(16),
                        new FallbackRenewalPolicyFloorValueRangeRule(6.5, 2084.1),
                        new FallbackRenewalPolicyCodePrefixRule("X"),
                        new FallbackRenewalPolicyAllowedLabelRule(new ArrayList<>(List.of("manual", "pending", "pending"))))));
    }
}
