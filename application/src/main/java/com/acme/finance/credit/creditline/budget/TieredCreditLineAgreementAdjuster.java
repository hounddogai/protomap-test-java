package com.acme.finance.credit.creditline.budget;

import java.util.List;

public record TieredCreditLineAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CreditLineAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CreditLineAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
