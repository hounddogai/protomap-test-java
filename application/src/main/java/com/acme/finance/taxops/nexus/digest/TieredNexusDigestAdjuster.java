package com.acme.finance.taxops.nexus.digest;

import java.util.List;

public record TieredNexusDigestAdjuster(List<Double> bounds, List<Double> rates) implements NexusDigestStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(NexusDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
