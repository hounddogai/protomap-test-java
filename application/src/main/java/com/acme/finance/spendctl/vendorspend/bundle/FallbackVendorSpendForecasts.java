package com.acme.finance.spendctl.vendorspend.bundle;

public final class FallbackVendorSpendForecasts {
    private FallbackVendorSpendForecasts() {}

    /** Starts a fallback vendor spend forecast in status idle. */
    public static FallbackVendorSpendForecast newFallbackVendorSpendForecast(String code, String name) {
        return new FallbackVendorSpendForecast(code, name, 0, 0.0, false, FallbackVendorSpendForecastStatus.IDLE);
    }
}
