package com.acme.finance.revrec.standaloneprice.digest;

public record CapStandalonePriceDigestAdjuster(double cap) implements StandalonePriceDigestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StandalonePriceDigest item, double value) {
        return Math.min(value, cap);
    }
}
