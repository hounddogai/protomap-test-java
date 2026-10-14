package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.List;

public final class ManualBillingPolicyRules {
    private ManualBillingPolicyRules() {}

    public static ManualBillingPolicyValidator defaultManualBillingPolicyValidator() {
        return new ManualBillingPolicyValidator(
                new ArrayList<>(List.of(
                        new ManualBillingPolicyBatchSizeRangeRule(1000, 3600),
                        new ManualBillingPolicyTimezoneLengthRule(80),
                        new ManualBillingPolicyRequiredTimezoneRule("manual billing policy needs a value"),
                        new ManualBillingPolicyAllowedTitleRule(new ArrayList<>(List.of("pending", "regional"))),
                        new ManualBillingPolicyCodePrefixRule("X"))));
    }
}
