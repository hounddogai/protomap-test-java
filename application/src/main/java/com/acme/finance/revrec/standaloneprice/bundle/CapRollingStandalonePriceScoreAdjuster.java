package com.acme.finance.revrec.standaloneprice.bundle;

public record CapRollingStandalonePriceScoreAdjuster(double cap) implements RollingStandalonePriceScoreAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingStandalonePriceScore item, double value) {
        return Math.min(value, cap);
    }
}
