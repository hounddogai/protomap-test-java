package com.acme.finance.revrec.billing.template;

import java.util.List;

public record TieredBillingAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BillingAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BillingAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
