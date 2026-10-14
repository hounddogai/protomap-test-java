package com.acme.finance.revrec.contract.quota;

import java.util.List;

public record TieredDefaultContractGroupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultContractGroupModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultContractGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
