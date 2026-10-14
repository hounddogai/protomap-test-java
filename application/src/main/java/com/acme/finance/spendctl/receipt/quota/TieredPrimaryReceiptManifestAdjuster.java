package com.acme.finance.spendctl.receipt.quota;

import java.util.List;

public record TieredPrimaryReceiptManifestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryReceiptManifestStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryReceiptManifest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
