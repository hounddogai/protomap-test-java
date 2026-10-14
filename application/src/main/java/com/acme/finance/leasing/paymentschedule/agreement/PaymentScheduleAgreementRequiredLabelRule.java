package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleAgreementRequiredLabelRule(String message) implements PaymentScheduleAgreementRule {
    @Override
    public List<String> check(PaymentScheduleAgreement item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
