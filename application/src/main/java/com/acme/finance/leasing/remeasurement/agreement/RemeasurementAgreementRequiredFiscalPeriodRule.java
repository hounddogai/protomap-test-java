package com.acme.finance.leasing.remeasurement.agreement;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementAgreementRequiredFiscalPeriodRule(String message) implements RemeasurementAgreementRule {
    @Override
    public List<String> check(RemeasurementAgreement item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
