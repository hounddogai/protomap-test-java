package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleBundleRules {
    private PaymentScheduleBundleRules() {}

    public static PaymentScheduleBundleValidator defaultPaymentScheduleBundleValidator() {
        return new PaymentScheduleBundleValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleBundleWeightRangeRule(9.4, 138.5),
                        new PaymentScheduleBundleBudgetRangeRule(4.8, 1233.1),
                        new PaymentScheduleBundleTaxRateRangeRule(7.0, 2595.8),
                        new PaymentScheduleBundleCodePrefixRule("REF"),
                        new PaymentScheduleBundleCodeLengthRule(64),
                        new PaymentScheduleBundleRequiredCodeRule("payment schedule bundle needs an entry"))));
    }
}
