package com.acme.finance.revrec.standaloneprice.pricewindow;

public record CapSeasonalStandalonePriceWindowAdjuster(double cap) implements SeasonalStandalonePriceWindowFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalStandalonePriceWindow item, double value) {
        return Math.min(value, cap);
    }
}
