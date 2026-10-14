package com.acme.finance.credit.covenant.allocation;

import java.util.List;

public record TieredCovenantPolicyAdjuster(List<Double> bounds, List<Double> rates) implements CovenantPolicyFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CovenantPolicy item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
