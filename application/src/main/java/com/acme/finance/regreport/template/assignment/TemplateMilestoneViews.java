package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateMilestoneViews {
    private TemplateMilestoneViews() {}

    public static TemplateMilestoneView toTemplateMilestoneView(TemplateMilestone item) {
        return new TemplateMilestoneView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getTimezone(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getGraceDays()),
                item.getChecksum(),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateMilestoneView> toTemplateMilestoneViews(List<TemplateMilestone> items) {
        List<TemplateMilestoneView> views = new ArrayList<>();
        for (TemplateMilestone item : items) {
            views.add(toTemplateMilestoneView(item));
        }
        return views;
    }

    public static double sumTemplateMilestoneView(TemplateMilestoneView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        return (double) parsedRetries + parsedCeiling + (double) parsedCreatedAt;
    }
}
