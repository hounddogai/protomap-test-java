package com.acme.finance.fpna.scenario.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalScenarioScheduleViews {
    private RegionalScenarioScheduleViews() {}

    public static RegionalScenarioScheduleView toRegionalScenarioScheduleView(RegionalScenarioSchedule item) {
        return new RegionalScenarioScheduleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.isApproved()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getExpiresAt()),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalScenarioScheduleView> toRegionalScenarioScheduleViews(List<RegionalScenarioSchedule> items) {
        List<RegionalScenarioScheduleView> views = new ArrayList<>();
        for (RegionalScenarioSchedule item : items) {
            views.add(toRegionalScenarioScheduleView(item));
        }
        return views;
    }

    public static double sumRegionalScenarioScheduleView(RegionalScenarioScheduleView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedRatio + parsedCeiling + (double) parsedExpiresAt;
    }
}
