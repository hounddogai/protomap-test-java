package com.acme.finance.revrec.standaloneprice.digest;

public record MinimumStandalonePriceDigestAdjuster(double minimum) implements StandalonePriceDigestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
