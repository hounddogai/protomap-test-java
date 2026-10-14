package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleAgreementCurrencyLengthRule(int maxLength) implements PaymentScheduleAgreementRule {
    @Override
    public List<String> check(PaymentScheduleAgreement item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
