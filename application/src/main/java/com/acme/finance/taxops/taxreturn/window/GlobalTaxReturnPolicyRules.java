package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;

public final class GlobalTaxReturnPolicyRules {
    private GlobalTaxReturnPolicyRules() {}

    public static GlobalTaxReturnPolicyValidator defaultGlobalTaxReturnPolicyValidator() {
        return new GlobalTaxReturnPolicyValidator(
                new ArrayList<>(List.of(
                        new GlobalTaxReturnPolicyApprovedGuardRule(2.6),
                        new GlobalTaxReturnPolicyRequiredNameRule("global tax return policy needs a value"),
                        new GlobalTaxReturnPolicyTaxRateRangeRule(2.5, 1870.1))));
    }
}
