package com.acme.finance.fpna.scenario.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyScenarioScheduleViews {
    private LegacyScenarioScheduleViews() {}

    public static LegacyScenarioScheduleView toLegacyScenarioScheduleView(LegacyScenarioSchedule item) {
        return new LegacyScenarioScheduleView(
                item.getCode(),
                item.getTitle(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyScenarioScheduleView> toLegacyScenarioScheduleViews(List<LegacyScenarioSchedule> items) {
        List<LegacyScenarioScheduleView> views = new ArrayList<>();
        for (LegacyScenarioSchedule item : items) {
            views.add(toLegacyScenarioScheduleView(item));
        }
        return views;
    }

    public static double sumLegacyScenarioScheduleView(LegacyScenarioScheduleView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedAmount + (double) parsedUpdatedAt + (double) parsedRetries;
    }
}
