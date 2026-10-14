package com.acme.finance.taxops.nexus.score;

public record NexusScoreMarginOffsetAdjuster(double weight) implements NexusScoreFactor {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(NexusScore item, double value) {
        return value + item.getMargin() * weight;
    }
}
