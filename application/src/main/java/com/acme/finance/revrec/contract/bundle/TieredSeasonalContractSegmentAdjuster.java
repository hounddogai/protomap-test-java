package com.acme.finance.revrec.contract.bundle;

import java.util.List;

public record TieredSeasonalContractSegmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalContractSegmentStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalContractSegment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
