package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.Map;

public record RegionCappedNexusWindowAdjuster(Map<String, Double> factors) implements CappedNexusWindowFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(CappedNexusWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
