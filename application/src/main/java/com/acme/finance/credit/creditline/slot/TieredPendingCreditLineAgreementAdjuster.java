package com.acme.finance.credit.creditline.slot;

import java.util.List;

public record TieredPendingCreditLineAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingCreditLineAgreementFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingCreditLineAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
