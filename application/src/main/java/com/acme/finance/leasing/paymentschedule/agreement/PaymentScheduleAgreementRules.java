package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleAgreementRules {
    private PaymentScheduleAgreementRules() {}

    public static PaymentScheduleAgreementValidator defaultPaymentScheduleAgreementValidator() {
        return new PaymentScheduleAgreementValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleAgreementRetriesRangeRule(32, 32),
                        new PaymentScheduleAgreementCurrencyLengthRule(1000),
                        new PaymentScheduleAgreementRequiredLabelRule("payment schedule agreement needs an entry"),
                        new PaymentScheduleAgreementAllowedCurrencyRule(new ArrayList<>()),
                        new PaymentScheduleAgreementWindowDaysRangeRule(80, 120))));
    }
}
