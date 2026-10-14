package com.acme.finance.leasing.paymentschedule.policy;

import java.util.ArrayList;
import java.util.List;

public final class PaymentSchedulePolicyRules {
    private PaymentSchedulePolicyRules() {}

    public static PaymentSchedulePolicyValidator defaultPaymentSchedulePolicyValidator() {
        return new PaymentSchedulePolicyValidator(
                new ArrayList<>(List.of(
                        new PaymentSchedulePolicyAllowedCodeRule(new ArrayList<>(List.of("strict", "lenient"))),
                        new PaymentSchedulePolicySourceLengthRule(1000),
                        new PaymentSchedulePolicyCodePrefixRule("ACM"),
                        new PaymentSchedulePolicyRequiredCodeRule("payment schedule policy needs a value"),
                        new PaymentSchedulePolicyRequiredRegionRule("payment schedule policy needs an entry"),
                        new PaymentSchedulePolicyCodeLengthRule(1000))));
    }
}
