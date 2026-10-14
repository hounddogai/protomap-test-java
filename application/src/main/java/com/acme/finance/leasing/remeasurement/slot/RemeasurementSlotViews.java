package com.acme.finance.leasing.remeasurement.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementSlotViews {
    private RemeasurementSlotViews() {}

    public static RemeasurementSlotView toRemeasurementSlotView(RemeasurementSlot item) {
        return new RemeasurementSlotView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getGlAccount(),
                item.getPhone(),
                Text.truncate(item.getDescription(), 120),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getCategory(), 80),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementSlotView> toRemeasurementSlotViews(List<RemeasurementSlot> items) {
        List<RemeasurementSlotView> views = new ArrayList<>();
        for (RemeasurementSlot item : items) {
            views.add(toRemeasurementSlotView(item));
        }
        return views;
    }

    public static double sumRemeasurementSlotView(RemeasurementSlotView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedDurationMinutes + (double) parsedStartsAt + parsedExposure;
    }
}
