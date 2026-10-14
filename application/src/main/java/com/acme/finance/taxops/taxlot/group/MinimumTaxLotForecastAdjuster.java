package com.acme.finance.taxops.taxlot.group;

public record MinimumTaxLotForecastAdjuster(double minimum) implements TaxLotForecastAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
