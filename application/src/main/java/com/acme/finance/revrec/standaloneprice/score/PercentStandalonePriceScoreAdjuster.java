package com.acme.finance.revrec.standaloneprice.score;

public record PercentStandalonePriceScoreAdjuster(double percent) implements StandalonePriceScoreFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StandalonePriceScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
