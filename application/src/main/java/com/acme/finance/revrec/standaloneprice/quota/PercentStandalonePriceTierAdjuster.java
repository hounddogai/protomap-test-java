package com.acme.finance.revrec.standaloneprice.quota;

public record PercentStandalonePriceTierAdjuster(double percent) implements StandalonePriceTierFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StandalonePriceTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
