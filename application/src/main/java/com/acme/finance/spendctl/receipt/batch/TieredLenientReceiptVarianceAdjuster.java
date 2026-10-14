package com.acme.finance.spendctl.receipt.batch;

import java.util.List;

public record TieredLenientReceiptVarianceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientReceiptVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientReceiptVariance item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
