package com.acme.finance.spendctl.vendorspend.plan;

public final class VendorSpendForecasts {
    private VendorSpendForecasts() {}

    /** Starts a vendor spend forecast in status new. */
    public static VendorSpendForecast newVendorSpendForecast(String code, String title) {
        return new VendorSpendForecast(code, title, 0.0, "", "", "", VendorSpendForecastStatus.NEW);
    }
}
