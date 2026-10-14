package com.acme.finance.taxops.nexus.budget;

import java.util.List;

public record TieredNexusQuotaAdjuster(List<Double> bounds, List<Double> rates) implements NexusQuotaFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(NexusQuota item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
