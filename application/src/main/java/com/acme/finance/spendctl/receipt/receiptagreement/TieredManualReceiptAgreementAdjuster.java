package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.List;

public record TieredManualReceiptAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ManualReceiptAgreementStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ManualReceiptAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
