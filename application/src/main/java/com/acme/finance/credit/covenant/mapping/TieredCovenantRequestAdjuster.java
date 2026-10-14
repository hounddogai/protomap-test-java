package com.acme.finance.credit.covenant.mapping;

import java.util.List;

public record TieredCovenantRequestAdjuster(List<Double> bounds, List<Double> rates) implements CovenantRequestStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CovenantRequest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
