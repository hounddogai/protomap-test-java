package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleRecordRules {
    private PaymentScheduleRecordRules() {}

    public static PaymentScheduleRecordValidator defaultPaymentScheduleRecordValidator() {
        return new PaymentScheduleRecordValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleRecordCountryLengthRule(80),
                        new PaymentScheduleRecordMinimumRangeRule(3.7, 1155.2),
                        new PaymentScheduleRecordAttemptsRangeRule(1000, 86400),
                        new PaymentScheduleRecordRequiredCountryRule("payment schedule record needs a value"),
                        new PaymentScheduleRecordRequiredInvoiceRefRule("payment schedule record needs a value"))));
    }
}
