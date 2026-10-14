package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.List;

public final class GlobalRenewalPolicyRules {
    private GlobalRenewalPolicyRules() {}

    public static GlobalRenewalPolicyValidator defaultGlobalRenewalPolicyValidator() {
        return new GlobalRenewalPolicyValidator(
                new ArrayList<>(List.of(
                        new GlobalRenewalPolicyInterestRateRangeRule(0.2, 1804.3),
                        new GlobalRenewalPolicyAttemptsRangeRule(16, 64),
                        new GlobalRenewalPolicyRequiredCodeRule("global renewal policy needs this field"))));
    }
}
