package com.acme.finance.leasing.remeasurement.agreement;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementAgreementRequiredCodeRule(String message) implements RemeasurementAgreementRule {
    @Override
    public List<String> check(RemeasurementAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
