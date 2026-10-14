package com.acme.finance.closeops.elimination.quota;

import java.util.List;

public record TieredEliminationRuleAdjuster(List<Double> bounds, List<Double> rates) implements EliminationRuleStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(EliminationRule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
