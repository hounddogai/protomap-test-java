package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalScheduleItemViews {
    private RegionalScheduleItemViews() {}

    public static RegionalScheduleItemView toRegionalScheduleItemView(RegionalScheduleItem item) {
        return new RegionalScheduleItemView(
                item.getCode(),
                item.getLabel(),
                item.getGlAccount(),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getName(),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalScheduleItemView> toRegionalScheduleItemViews(List<RegionalScheduleItem> items) {
        List<RegionalScheduleItemView> views = new ArrayList<>();
        for (RegionalScheduleItem item : items) {
            views.add(toRegionalScheduleItemView(item));
        }
        return views;
    }

    public static double sumRegionalScheduleItemView(RegionalScheduleItemView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedCost + parsedInterestRate + (double) parsedExpiresAt;
    }
}
