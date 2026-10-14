package com.acme.finance.revrec.standaloneprice.digest;

public record PercentStandalonePriceDigestAdjuster(double percent) implements StandalonePriceDigestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StandalonePriceDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
