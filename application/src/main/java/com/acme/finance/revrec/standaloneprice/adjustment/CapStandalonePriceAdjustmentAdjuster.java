package com.acme.finance.revrec.standaloneprice.adjustment;

public record CapStandalonePriceAdjustmentAdjuster(double cap) implements StandalonePriceAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StandalonePriceAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
