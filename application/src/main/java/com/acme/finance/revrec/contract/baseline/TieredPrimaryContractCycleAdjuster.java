package com.acme.finance.revrec.contract.baseline;

import java.util.List;

public record TieredPrimaryContractCycleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryContractCycleStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryContractCycle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
