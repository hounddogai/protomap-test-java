package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleCycleRules {
    private PaymentScheduleCycleRules() {}

    public static PaymentScheduleCycleValidator defaultPaymentScheduleCycleValidator() {
        return new PaymentScheduleCycleValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleCycleCodePrefixRule("OPS"),
                        new PaymentScheduleCycleWindowDaysRangeRule(32, 255),
                        new PaymentScheduleCycleRequiredTitleRule("payment schedule cycle needs an entry"),
                        new PaymentScheduleCycleTitleLengthRule(32),
                        new PaymentScheduleCycleCodeLengthRule(3600))));
    }
}
