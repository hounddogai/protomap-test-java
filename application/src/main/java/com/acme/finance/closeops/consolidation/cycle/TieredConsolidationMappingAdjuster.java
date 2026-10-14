package com.acme.finance.closeops.consolidation.cycle;

import java.util.List;

public record TieredConsolidationMappingAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ConsolidationMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ConsolidationMapping item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
