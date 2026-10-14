package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateMetricViews {
    private TemplateMetricViews() {}

    public static TemplateMetricView toTemplateMetricView(TemplateMetric item) {
        return new TemplateMetricView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getDescription(),
                Integer.toString(item.getEndsAt()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateMetricView> toTemplateMetricViews(List<TemplateMetric> items) {
        List<TemplateMetricView> views = new ArrayList<>();
        for (TemplateMetric item : items) {
            views.add(toTemplateMetricView(item));
        }
        return views;
    }

    public static double sumTemplateMetricView(TemplateMetricView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        return parsedAmount + (double) parsedEndsAt + parsedMaximum;
    }
}
