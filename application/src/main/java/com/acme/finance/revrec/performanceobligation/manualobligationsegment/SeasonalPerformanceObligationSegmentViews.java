package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalPerformanceObligationSegmentViews {
    private SeasonalPerformanceObligationSegmentViews() {}

    public static SeasonalPerformanceObligationSegmentView toSeasonalPerformanceObligationSegmentView(SeasonalPerformanceObligationSegment item) {
        return new SeasonalPerformanceObligationSegmentView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getStartsAt()),
                item.getRegion(),
                String.valueOf(item.isPinned()),
                item.getExternalRef(),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalPerformanceObligationSegmentView> toSeasonalPerformanceObligationSegmentViews(List<SeasonalPerformanceObligationSegment> items) {
        List<SeasonalPerformanceObligationSegmentView> views = new ArrayList<>();
        for (SeasonalPerformanceObligationSegment item : items) {
            views.add(toSeasonalPerformanceObligationSegmentView(item));
        }
        return views;
    }

    public static double sumSeasonalPerformanceObligationSegmentView(SeasonalPerformanceObligationSegmentView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return (double) parsedStartsAt + parsedMinimum;
    }
}
