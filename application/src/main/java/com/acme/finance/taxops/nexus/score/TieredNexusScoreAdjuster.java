package com.acme.finance.taxops.nexus.score;

import java.util.List;

public record TieredNexusScoreAdjuster(List<Double> bounds, List<Double> rates) implements NexusScoreFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(NexusScore item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
