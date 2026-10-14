package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementDraftViews {
    private RemeasurementDraftViews() {}

    public static RemeasurementDraftView toRemeasurementDraftView(RemeasurementDraft item) {
        return new RemeasurementDraftView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementDraftView> toRemeasurementDraftViews(List<RemeasurementDraft> items) {
        List<RemeasurementDraftView> views = new ArrayList<>();
        for (RemeasurementDraft item : items) {
            views.add(toRemeasurementDraftView(item));
        }
        return views;
    }

    public static double sumRemeasurementDraftView(RemeasurementDraftView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedScore + parsedPrincipal + (double) parsedUpdatedAt;
    }
}
