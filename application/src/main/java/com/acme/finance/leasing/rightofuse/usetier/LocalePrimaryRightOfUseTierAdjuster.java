package com.acme.finance.leasing.rightofuse.usetier;

import java.util.Map;

public record LocalePrimaryRightOfUseTierAdjuster(Map<String, Double> factors) implements PrimaryRightOfUseTierStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(PrimaryRightOfUseTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
