package com.acme.finance.revrec.standaloneprice.score;

public record CapStandalonePriceScoreAdjuster(double cap) implements StandalonePriceScoreFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StandalonePriceScore item, double value) {
        return Math.min(value, cap);
    }
}
