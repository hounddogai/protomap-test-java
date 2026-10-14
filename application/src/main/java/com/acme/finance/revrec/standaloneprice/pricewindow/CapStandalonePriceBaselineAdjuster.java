package com.acme.finance.revrec.standaloneprice.pricewindow;

public record CapStandalonePriceBaselineAdjuster(double cap) implements StandalonePriceBaselineFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StandalonePriceBaseline item, double value) {
        return Math.min(value, cap);
    }
}
