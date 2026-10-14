package com.acme.finance.revrec.standaloneprice.checkpoint;

public record CapStandalonePriceCheckpointAdjuster(double cap) implements StandalonePriceCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StandalonePriceCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
