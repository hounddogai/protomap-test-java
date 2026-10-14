package com.acme.finance.revrec.standaloneprice.pricemanifest;

public record CapCappedStandalonePriceWindowAdjuster(double cap) implements CappedStandalonePriceWindowFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedStandalonePriceWindow item, double value) {
        return Math.min(value, cap);
    }
}
