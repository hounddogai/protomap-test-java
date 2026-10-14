package com.acme.finance.taxops.taxlot.group;

public record TaxLotForecastAmountOffsetAdjuster(double weight) implements TaxLotForecastAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(TaxLotForecast item, double value) {
        return value + item.getAmount() * weight;
    }
}
