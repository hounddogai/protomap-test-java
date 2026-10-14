package com.acme.finance.revrec.standaloneprice.score;

public record CapPrimaryStandalonePriceScoreAdjuster(double cap) implements PrimaryStandalonePriceScoreStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryStandalonePriceScore item, double value) {
        return Math.min(value, cap);
    }
}
