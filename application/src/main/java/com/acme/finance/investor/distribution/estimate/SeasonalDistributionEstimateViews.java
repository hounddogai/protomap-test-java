package com.acme.finance.investor.distribution.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalDistributionEstimateViews {
    private SeasonalDistributionEstimateViews() {}

    public static SeasonalDistributionEstimateView toSeasonalDistributionEstimateView(SeasonalDistributionEstimate item) {
        return new SeasonalDistributionEstimateView(
                item.getCode(),
                item.getTitle(),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isPinned()),
                item.getChecksum(),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalDistributionEstimateView> toSeasonalDistributionEstimateViews(List<SeasonalDistributionEstimate> items) {
        List<SeasonalDistributionEstimateView> views = new ArrayList<>();
        for (SeasonalDistributionEstimate item : items) {
            views.add(toSeasonalDistributionEstimateView(item));
        }
        return views;
    }

    public static double sumSeasonalDistributionEstimateView(SeasonalDistributionEstimateView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedWeight + parsedTaxRate + (double) parsedDurationMinutes;
    }
}
