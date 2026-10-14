package com.acme.finance.leasing.rightofuse.budget;

import java.util.List;

public record TieredTieredRightOfUseBudgetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TieredRightOfUseBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TieredRightOfUseBudget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
