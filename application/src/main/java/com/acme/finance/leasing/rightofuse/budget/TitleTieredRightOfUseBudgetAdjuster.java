package com.acme.finance.leasing.rightofuse.budget;

import java.util.Map;

public record TitleTieredRightOfUseBudgetAdjuster(Map<String, Double> factors) implements TieredRightOfUseBudgetFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TieredRightOfUseBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
