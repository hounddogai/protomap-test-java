package com.acme.finance.credit.exposure.exposurebundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackExposureMappingViews {
    private FallbackExposureMappingViews() {}

    public static FallbackExposureMappingView toFallbackExposureMappingView(FallbackExposureMapping item) {
        return new FallbackExposureMappingView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getLabel(),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackExposureMappingView> toFallbackExposureMappingViews(List<FallbackExposureMapping> items) {
        List<FallbackExposureMappingView> views = new ArrayList<>();
        for (FallbackExposureMapping item : items) {
            views.add(toFallbackExposureMappingView(item));
        }
        return views;
    }

    public static double sumFallbackExposureMappingView(FallbackExposureMappingView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedRetries + (double) parsedTenorDays + parsedMargin;
    }
}
