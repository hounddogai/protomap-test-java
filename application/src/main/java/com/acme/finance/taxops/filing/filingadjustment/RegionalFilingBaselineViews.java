package com.acme.finance.taxops.filing.filingadjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalFilingBaselineViews {
    private RegionalFilingBaselineViews() {}

    public static RegionalFilingBaselineView toRegionalFilingBaselineView(RegionalFilingBaseline item) {
        return new RegionalFilingBaselineView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getWindowDays()),
                item.getCategory(),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalFilingBaselineView> toRegionalFilingBaselineViews(List<RegionalFilingBaseline> items) {
        List<RegionalFilingBaselineView> views = new ArrayList<>();
        for (RegionalFilingBaseline item : items) {
            views.add(toRegionalFilingBaselineView(item));
        }
        return views;
    }

    public static double sumRegionalFilingBaselineView(RegionalFilingBaselineView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedRetries + parsedPrincipal + parsedExposure;
    }
}
