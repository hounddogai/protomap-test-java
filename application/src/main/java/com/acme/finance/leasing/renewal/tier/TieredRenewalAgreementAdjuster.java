package com.acme.finance.leasing.renewal.tier;

import java.util.List;

public record TieredRenewalAgreementAdjuster(List<Double> bounds, List<Double> rates) implements RenewalAgreementStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RenewalAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
