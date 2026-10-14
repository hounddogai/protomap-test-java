package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalFilingEstimateViews {
    private SeasonalFilingEstimateViews() {}

    public static SeasonalFilingEstimateView toSeasonalFilingEstimateView(SeasonalFilingEstimate item) {
        return new SeasonalFilingEstimateView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalFilingEstimateView> toSeasonalFilingEstimateViews(List<SeasonalFilingEstimate> items) {
        List<SeasonalFilingEstimateView> views = new ArrayList<>();
        for (SeasonalFilingEstimate item : items) {
            views.add(toSeasonalFilingEstimateView(item));
        }
        return views;
    }

    public static double sumSeasonalFilingEstimateView(SeasonalFilingEstimateView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedEndsAt + parsedDiscount + parsedPrincipal;
    }
}
