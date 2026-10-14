package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleAllocationRules {
    private PaymentScheduleAllocationRules() {}

    public static PaymentScheduleAllocationValidator defaultPaymentScheduleAllocationValidator() {
        return new PaymentScheduleAllocationValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleAllocationRequiredUnitRule("payment schedule allocation needs a value"),
                        new PaymentScheduleAllocationCodeLengthRule(86400),
                        new PaymentScheduleAllocationRequiredLabelRule("payment schedule allocation needs this field"),
                        new PaymentScheduleAllocationAllowedUnitRule(new ArrayList<>(List.of("regional", "strict", "default"))))));
    }
}
