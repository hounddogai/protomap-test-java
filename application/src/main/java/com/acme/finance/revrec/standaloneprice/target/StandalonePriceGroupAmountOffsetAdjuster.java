package com.acme.finance.revrec.standaloneprice.target;

public record StandalonePriceGroupAmountOffsetAdjuster(double weight) implements StandalonePriceGroupModifier {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(StandalonePriceGroup item, double value) {
        return value + item.getAmount() * weight;
    }
}
