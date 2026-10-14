package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachTemplateViews {
    private LimitBreachTemplateViews() {}

    public static LimitBreachTemplateView toLimitBreachTemplateView(LimitBreachTemplate item) {
        return new LimitBreachTemplateView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachTemplateView> toLimitBreachTemplateViews(List<LimitBreachTemplate> items) {
        List<LimitBreachTemplateView> views = new ArrayList<>();
        for (LimitBreachTemplate item : items) {
            views.add(toLimitBreachTemplateView(item));
        }
        return views;
    }

    public static double sumLimitBreachTemplateView(LimitBreachTemplateView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedCeiling + (double) parsedPriority + (double) parsedVersion;
    }
}
