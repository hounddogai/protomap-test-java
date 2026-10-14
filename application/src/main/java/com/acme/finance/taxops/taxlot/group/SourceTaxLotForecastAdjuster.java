package com.acme.finance.taxops.taxlot.group;

import java.util.Map;

public record SourceTaxLotForecastAdjuster(Map<String, Double> factors) implements TaxLotForecastAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(TaxLotForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
