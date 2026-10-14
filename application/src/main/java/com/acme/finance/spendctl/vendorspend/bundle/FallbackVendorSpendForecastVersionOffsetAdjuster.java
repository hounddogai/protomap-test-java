package com.acme.finance.spendctl.vendorspend.bundle;

public record FallbackVendorSpendForecastVersionOffsetAdjuster(
        double weight) implements FallbackVendorSpendForecastFactor {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(FallbackVendorSpendForecast item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
