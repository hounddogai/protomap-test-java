package com.acme.finance.spendctl.vendorspend.bundle;

public record PercentFallbackVendorSpendForecastAdjuster(double percent) implements FallbackVendorSpendForecastFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackVendorSpendForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
