package com.acme.finance.revrec.standaloneprice.pricetarget;

public record CapStandalonePriceWindowAdjuster(double cap) implements StandalonePriceWindowModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StandalonePriceWindow item, double value) {
        return Math.min(value, cap);
    }
}
