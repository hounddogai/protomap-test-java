package com.acme.finance.taxops.taxlot.request;

public record TaxLotRequestScoreOffsetAdjuster(double weight) implements TaxLotRequestModifier {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(TaxLotRequest item, double value) {
        return value + item.getScore() * weight;
    }
}
