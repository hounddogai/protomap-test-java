package com.acme.finance.revrec.standaloneprice.checkpoint;

public record PercentStandalonePriceCheckpointAdjuster(double percent) implements StandalonePriceCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StandalonePriceCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
