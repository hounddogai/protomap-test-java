package com.acme.finance.revrec.contract.segment;

import java.util.List;

public record TieredDefaultContractBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultContractBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultContractBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
