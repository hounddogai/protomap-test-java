package com.acme.finance.taxops.taxlot.forecast;

public record TaxLotBaselineAmountOffsetAdjuster(double weight) implements TaxLotBaselineModifier {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(TaxLotBaseline item, double value) {
        return value + item.getAmount() * weight;
    }
}
