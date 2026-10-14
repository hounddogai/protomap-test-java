package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotForecastAdjuster(double step) implements TaxLotForecastAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
