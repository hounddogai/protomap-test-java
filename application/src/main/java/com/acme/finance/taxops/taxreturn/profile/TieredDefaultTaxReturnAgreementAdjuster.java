package com.acme.finance.taxops.taxreturn.profile;

import java.util.List;

public record TieredDefaultTaxReturnAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultTaxReturnAgreementFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultTaxReturnAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
