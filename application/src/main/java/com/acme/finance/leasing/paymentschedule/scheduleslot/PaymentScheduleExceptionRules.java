package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleExceptionRules {
    private PaymentScheduleExceptionRules() {}

    public static PaymentScheduleExceptionValidator defaultPaymentScheduleExceptionValidator() {
        return new PaymentScheduleExceptionValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleExceptionAllowedChannelRule(new ArrayList<>(List.of("legacy", "rolling", "primary"))),
                        new PaymentScheduleExceptionPrincipalRangeRule(9.7, 805.5),
                        new PaymentScheduleExceptionRequiredChannelRule("payment schedule exception needs a value"),
                        new PaymentScheduleExceptionCodePrefixRule("OPS"))));
    }
}
