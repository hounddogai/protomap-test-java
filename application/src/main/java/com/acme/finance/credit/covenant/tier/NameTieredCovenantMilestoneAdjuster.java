package com.acme.finance.credit.covenant.tier;

import java.util.Map;

public record NameTieredCovenantMilestoneAdjuster(
        Map<String, Double> factors) implements TieredCovenantMilestoneFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TieredCovenantMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
