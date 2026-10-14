package com.acme.finance.revrec.standaloneprice.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStandalonePriceCheckpointAdjuster(double step) implements StandalonePriceCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StandalonePriceCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
