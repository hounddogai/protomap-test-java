package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.Map;

public record NameFallbackVendorSpendForecastAdjuster(
        Map<String, Double> factors) implements FallbackVendorSpendForecastFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(FallbackVendorSpendForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
