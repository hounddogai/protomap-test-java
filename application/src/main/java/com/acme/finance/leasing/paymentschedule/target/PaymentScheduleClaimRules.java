package com.acme.finance.leasing.paymentschedule.target;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleClaimRules {
    private PaymentScheduleClaimRules() {}

    public static PaymentScheduleClaimValidator defaultPaymentScheduleClaimValidator() {
        return new PaymentScheduleClaimValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleClaimTitleLengthRule(86400),
                        new PaymentScheduleClaimAllowedCodeRule(new ArrayList<>()),
                        new PaymentScheduleClaimCodeLengthRule(1000))));
    }
}
