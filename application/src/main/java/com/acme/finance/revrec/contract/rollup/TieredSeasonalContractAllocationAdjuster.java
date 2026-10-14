package com.acme.finance.revrec.contract.rollup;

import java.util.List;

public record TieredSeasonalContractAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalContractAllocationModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalContractAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
