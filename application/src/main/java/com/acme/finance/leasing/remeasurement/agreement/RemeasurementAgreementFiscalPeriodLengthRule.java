package com.acme.finance.leasing.remeasurement.agreement;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementAgreementFiscalPeriodLengthRule(int maxLength) implements RemeasurementAgreementRule {
    @Override
    public List<String> check(RemeasurementAgreement item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
