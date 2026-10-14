package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.List;

public record TieredScheduledCashPositionAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledCashPositionAgreementFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledCashPositionAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
