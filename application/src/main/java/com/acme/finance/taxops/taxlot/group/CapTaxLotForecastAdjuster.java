package com.acme.finance.taxops.taxlot.group;

public record CapTaxLotForecastAdjuster(double cap) implements TaxLotForecastAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotForecast item, double value) {
        return Math.min(value, cap);
    }
}
