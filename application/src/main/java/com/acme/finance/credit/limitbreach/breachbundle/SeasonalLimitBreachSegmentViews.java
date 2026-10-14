package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalLimitBreachSegmentViews {
    private SeasonalLimitBreachSegmentViews() {}

    public static SeasonalLimitBreachSegmentView toSeasonalLimitBreachSegmentView(SeasonalLimitBreachSegment item) {
        return new SeasonalLimitBreachSegmentView(
                item.getCode(),
                item.getLabel(),
                item.getSegment(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getSummary(),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalLimitBreachSegmentView> toSeasonalLimitBreachSegmentViews(List<SeasonalLimitBreachSegment> items) {
        List<SeasonalLimitBreachSegmentView> views = new ArrayList<>();
        for (SeasonalLimitBreachSegment item : items) {
            views.add(toSeasonalLimitBreachSegmentView(item));
        }
        return views;
    }

    public static double sumSeasonalLimitBreachSegmentView(SeasonalLimitBreachSegmentView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedCost = Double.parseDouble(view.costText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedDurationMinutes + parsedCost + (double) parsedWindowDays;
    }
}
