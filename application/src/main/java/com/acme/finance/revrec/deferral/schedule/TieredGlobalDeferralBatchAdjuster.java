package com.acme.finance.revrec.deferral.schedule;

import java.util.List;

public record TieredGlobalDeferralBatchAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalDeferralBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalDeferralBatch item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
