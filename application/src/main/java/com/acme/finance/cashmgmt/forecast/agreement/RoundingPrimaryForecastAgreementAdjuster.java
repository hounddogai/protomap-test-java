package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryForecastAgreementAdjuster(double step) implements PrimaryForecastAgreementStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryForecastAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
