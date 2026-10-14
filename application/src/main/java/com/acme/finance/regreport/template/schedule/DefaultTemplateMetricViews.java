package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultTemplateMetricViews {
    private DefaultTemplateMetricViews() {}

    public static DefaultTemplateMetricView toDefaultTemplateMetricView(DefaultTemplateMetric item) {
        return new DefaultTemplateMetricView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultTemplateMetricView> toDefaultTemplateMetricViews(List<DefaultTemplateMetric> items) {
        List<DefaultTemplateMetricView> views = new ArrayList<>();
        for (DefaultTemplateMetric item : items) {
            views.add(toDefaultTemplateMetricView(item));
        }
        return views;
    }

    public static double sumDefaultTemplateMetricView(DefaultTemplateMetricView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedBudget = Double.parseDouble(view.budgetText());
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedMaximum + parsedBudget + parsedAmount;
    }
}
