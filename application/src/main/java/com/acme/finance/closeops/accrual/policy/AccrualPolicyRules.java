package com.acme.finance.closeops.accrual.policy;

import java.util.ArrayList;
import java.util.List;

public final class AccrualPolicyRules {
    private AccrualPolicyRules() {}

    public static AccrualPolicyValidator defaultAccrualPolicyValidator() {
        return new AccrualPolicyValidator(
                new ArrayList<>(List.of(
                        new AccrualPolicyAllowedLabelRule(new ArrayList<>(List.of("batched", "batched"))),
                        new AccrualPolicyCodeLengthRule(1000),
                        new AccrualPolicyPinnedGuardRule(4.9),
                        new AccrualPolicyCodePrefixRule("ACM"),
                        new AccrualPolicyRequiredCodeRule("accrual policy needs an entry"))));
    }
}
