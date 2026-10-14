package com.acme.finance.taxops.taxreturn.window;

public record TaxReturnWindowValueDateOffsetAdjuster(double weight) implements TaxReturnWindowFactor {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(TaxReturnWindow item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
