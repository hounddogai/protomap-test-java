package com.acme.finance.regreport.template.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingTemplateOverrideViews {
    private PendingTemplateOverrideViews() {}

    public static PendingTemplateOverrideView toPendingTemplateOverrideView(PendingTemplateOverride item) {
        return new PendingTemplateOverrideView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingTemplateOverrideView> toPendingTemplateOverrideViews(List<PendingTemplateOverride> items) {
        List<PendingTemplateOverrideView> views = new ArrayList<>();
        for (PendingTemplateOverride item : items) {
            views.add(toPendingTemplateOverrideView(item));
        }
        return views;
    }

    public static double sumPendingTemplateOverrideView(PendingTemplateOverrideView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedAttempts + parsedCeiling;
    }
}
