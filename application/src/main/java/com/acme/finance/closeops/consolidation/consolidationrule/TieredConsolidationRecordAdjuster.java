package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.List;

public record TieredConsolidationRecordAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ConsolidationRecordModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ConsolidationRecord item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
