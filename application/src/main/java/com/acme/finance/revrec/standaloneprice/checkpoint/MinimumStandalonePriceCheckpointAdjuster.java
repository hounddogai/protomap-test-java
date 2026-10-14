package com.acme.finance.revrec.standaloneprice.checkpoint;

public record MinimumStandalonePriceCheckpointAdjuster(double minimum) implements StandalonePriceCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
