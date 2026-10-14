package com.acme.finance.closeops.accrual.digest;

import java.util.List;

public record TieredLenientAccrualDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientAccrualDigestStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientAccrualDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
