package com.acme.finance.spendctl.receipt.score;

import java.util.List;

public record TieredReceiptAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ReceiptAgreementFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ReceiptAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
