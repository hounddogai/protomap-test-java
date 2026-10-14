package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientPerformanceObligationProfileViews {
    private LenientPerformanceObligationProfileViews() {}

    public static LenientPerformanceObligationProfileView toLenientPerformanceObligationProfileView(LenientPerformanceObligationProfile item) {
        return new LenientPerformanceObligationProfileView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getTenorDays()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientPerformanceObligationProfileView> toLenientPerformanceObligationProfileViews(List<LenientPerformanceObligationProfile> items) {
        List<LenientPerformanceObligationProfileView> views = new ArrayList<>();
        for (LenientPerformanceObligationProfile item : items) {
            views.add(toLenientPerformanceObligationProfileView(item));
        }
        return views;
    }

    public static double sumLenientPerformanceObligationProfileView(LenientPerformanceObligationProfileView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return parsedPrincipal + (double) parsedTenorDays;
    }
}
