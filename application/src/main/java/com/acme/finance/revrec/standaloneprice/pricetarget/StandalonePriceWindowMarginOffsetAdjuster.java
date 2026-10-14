package com.acme.finance.revrec.standaloneprice.pricetarget;

public record StandalonePriceWindowMarginOffsetAdjuster(double weight) implements StandalonePriceWindowModifier {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(StandalonePriceWindow item, double value) {
        return value + item.getMargin() * weight;
    }
}
