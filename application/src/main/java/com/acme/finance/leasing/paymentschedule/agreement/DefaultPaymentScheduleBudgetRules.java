package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.ArrayList;
import java.util.List;

public final class DefaultPaymentScheduleBudgetRules {
    private DefaultPaymentScheduleBudgetRules() {}

    public static DefaultPaymentScheduleBudgetValidator defaultDefaultPaymentScheduleBudgetValidator() {
        return new DefaultPaymentScheduleBudgetValidator(
                new ArrayList<>(List.of(
                        new DefaultPaymentScheduleBudgetCodePrefixRule("Q"),
                        new DefaultPaymentScheduleBudgetCreatedAtRangeRule(64, 3600),
                        new DefaultPaymentScheduleBudgetRequiredCodeRule("default payment schedule budget needs a value"))));
    }
}
