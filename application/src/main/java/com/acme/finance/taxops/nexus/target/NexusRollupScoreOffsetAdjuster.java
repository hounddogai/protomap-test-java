package com.acme.finance.taxops.nexus.target;

public record NexusRollupScoreOffsetAdjuster(double weight) implements NexusRollupStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(NexusRollup item, double value) {
        return value + item.getScore() * weight;
    }
}
