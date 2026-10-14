package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientRemeasurementRollupViews {
    private LenientRemeasurementRollupViews() {}

    public static LenientRemeasurementRollupView toLenientRemeasurementRollupView(LenientRemeasurementRollup item) {
        return new LenientRemeasurementRollupView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getDurationMinutes()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientRemeasurementRollupView> toLenientRemeasurementRollupViews(List<LenientRemeasurementRollup> items) {
        List<LenientRemeasurementRollupView> views = new ArrayList<>();
        for (LenientRemeasurementRollup item : items) {
            views.add(toLenientRemeasurementRollupView(item));
        }
        return views;
    }

    public static double sumLenientRemeasurementRollupView(LenientRemeasurementRollupView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedUpdatedAt + (double) parsedDurationMinutes + parsedRatio;
    }
}
