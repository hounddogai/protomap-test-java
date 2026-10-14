package com.acme.finance.leasing.paymentschedule.draft;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleDraftRules {
    private PaymentScheduleDraftRules() {}

    public static PaymentScheduleDraftValidator defaultPaymentScheduleDraftValidator() {
        return new PaymentScheduleDraftValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleDraftLedgerCodeLengthRule(1000),
                        new PaymentScheduleDraftContactEmailLengthRule(3600),
                        new PaymentScheduleDraftVersionRangeRule(64, 120))));
    }
}
