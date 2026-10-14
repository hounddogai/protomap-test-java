package com.acme.finance.revrec.standaloneprice.checkpoint;

public record StandalonePriceCheckpointAttemptsOffsetAdjuster(
        double weight) implements StandalonePriceCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(StandalonePriceCheckpoint item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
