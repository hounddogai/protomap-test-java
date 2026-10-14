package com.acme.finance.spendctl.vendorspend.bundle;

public record CapFallbackVendorSpendForecastAdjuster(double cap) implements FallbackVendorSpendForecastFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackVendorSpendForecast item, double value) {
        return Math.min(value, cap);
    }
}
