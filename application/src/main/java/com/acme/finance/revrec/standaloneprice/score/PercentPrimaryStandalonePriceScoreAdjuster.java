package com.acme.finance.revrec.standaloneprice.score;

public record PercentPrimaryStandalonePriceScoreAdjuster(double percent) implements PrimaryStandalonePriceScoreStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryStandalonePriceScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
