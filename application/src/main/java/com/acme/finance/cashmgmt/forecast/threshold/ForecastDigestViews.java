package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastDigestViews {
    private ForecastDigestViews() {}

    public static ForecastDigestView toForecastDigestView(ForecastDigest item) {
        return new ForecastDigestView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getPhone(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastDigestView> toForecastDigestViews(List<ForecastDigest> items) {
        List<ForecastDigestView> views = new ArrayList<>();
        for (ForecastDigest item : items) {
            views.add(toForecastDigestView(item));
        }
        return views;
    }

    public static double sumForecastDigestView(ForecastDigestView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedRate + parsedTaxRate + (double) parsedTenorDays;
    }
}
