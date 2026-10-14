package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateSnapshotViews {
    private TemplateSnapshotViews() {}

    public static TemplateSnapshotView toTemplateSnapshotView(TemplateSnapshot item) {
        return new TemplateSnapshotView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Text.truncate(item.getPhone(), 80),
                Text.truncate(item.getCategory(), 120),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateSnapshotView> toTemplateSnapshotViews(List<TemplateSnapshot> items) {
        List<TemplateSnapshotView> views = new ArrayList<>();
        for (TemplateSnapshot item : items) {
            views.add(toTemplateSnapshotView(item));
        }
        return views;
    }

    public static double sumTemplateSnapshotView(TemplateSnapshotView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return (double) parsedAttempts + parsedExposure + parsedBudget;
    }
}
