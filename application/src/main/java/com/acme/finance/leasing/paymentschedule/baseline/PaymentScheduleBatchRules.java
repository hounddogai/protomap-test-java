package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleBatchRules {
    private PaymentScheduleBatchRules() {}

    public static PaymentScheduleBatchValidator defaultPaymentScheduleBatchValidator() {
        return new PaymentScheduleBatchValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleBatchRequiredNameRule("payment schedule batch needs a value"),
                        new PaymentScheduleBatchRequiredCodeRule("payment schedule batch needs this field"),
                        new PaymentScheduleBatchStartsAtRangeRule(255, 1000),
                        new PaymentScheduleBatchRequiredUnitRule("payment schedule batch needs an entry"))));
    }
}
