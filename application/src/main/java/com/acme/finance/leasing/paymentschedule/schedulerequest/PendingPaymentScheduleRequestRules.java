package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.ArrayList;
import java.util.List;

public final class PendingPaymentScheduleRequestRules {
    private PendingPaymentScheduleRequestRules() {}

    public static PendingPaymentScheduleRequestValidator defaultPendingPaymentScheduleRequestValidator() {
        return new PendingPaymentScheduleRequestValidator(
                new ArrayList<>(List.of(
                        new PendingPaymentScheduleRequestCodePrefixRule("X"),
                        new PendingPaymentScheduleRequestCounterpartyLengthRule(1000),
                        new PendingPaymentScheduleRequestTitleLengthRule(255),
                        new PendingPaymentScheduleRequestAllowedCodeRule(
                                new ArrayList<>(List.of("default", "rolling", "pending"))),
                        new PendingPaymentScheduleRequestCodeLengthRule(1000))));
    }
}
