package com.acme.finance.taxops.taxlot.preference;

public record SeasonalTaxLotForecastDiscountOffsetAdjuster(double weight) implements SeasonalTaxLotForecastStep {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(SeasonalTaxLotForecast item, double value) {
        return value + item.getDiscount() * weight;
    }
}
