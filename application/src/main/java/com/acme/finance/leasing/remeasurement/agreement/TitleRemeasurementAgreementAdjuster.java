package com.acme.finance.leasing.remeasurement.agreement;

import java.util.Map;

public record TitleRemeasurementAgreementAdjuster(
        Map<String, Double> factors) implements RemeasurementAgreementAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RemeasurementAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
