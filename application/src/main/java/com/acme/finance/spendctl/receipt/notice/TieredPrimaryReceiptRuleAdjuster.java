package com.acme.finance.spendctl.receipt.notice;

import java.util.List;

public record TieredPrimaryReceiptRuleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryReceiptRuleStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryReceiptRule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
