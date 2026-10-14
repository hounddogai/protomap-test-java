package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackVendorSpendForecastViews {
    private FallbackVendorSpendForecastViews() {}

    public static FallbackVendorSpendForecastView toFallbackVendorSpendForecastView(FallbackVendorSpendForecast item) {
        return new FallbackVendorSpendForecastView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackVendorSpendForecastView> toFallbackVendorSpendForecastViews(List<FallbackVendorSpendForecast> items) {
        List<FallbackVendorSpendForecastView> views = new ArrayList<>();
        for (FallbackVendorSpendForecast item : items) {
            views.add(toFallbackVendorSpendForecastView(item));
        }
        return views;
    }

    public static double sumFallbackVendorSpendForecastView(FallbackVendorSpendForecastView view) {
        int parsedVersion = Integer.parseInt(view.version());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedVersion + parsedCeiling;
    }
}
