package com.acme.finance.revrec.standaloneprice.request;

public record CapGlobalStandalonePriceVarianceAdjuster(double cap) implements GlobalStandalonePriceVarianceModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalStandalonePriceVariance item, double value) {
        return Math.min(value, cap);
    }
}
