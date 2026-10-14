package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateAllocationViews {
    private TemplateAllocationViews() {}

    public static TemplateAllocationView toTemplateAllocationView(TemplateAllocation item) {
        return new TemplateAllocationView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateAllocationView> toTemplateAllocationViews(List<TemplateAllocation> items) {
        List<TemplateAllocationView> views = new ArrayList<>();
        for (TemplateAllocation item : items) {
            views.add(toTemplateAllocationView(item));
        }
        return views;
    }

    public static double sumTemplateAllocationView(TemplateAllocationView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        return (double) parsedAttempts + (double) parsedUpdatedAt + (double) parsedDurationMinutes;
    }
}
