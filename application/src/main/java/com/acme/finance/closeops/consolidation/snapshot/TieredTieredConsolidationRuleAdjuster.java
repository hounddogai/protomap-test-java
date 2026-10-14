package com.acme.finance.closeops.consolidation.snapshot;

import java.util.List;

public record TieredTieredConsolidationRuleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TieredConsolidationRuleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TieredConsolidationRule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
