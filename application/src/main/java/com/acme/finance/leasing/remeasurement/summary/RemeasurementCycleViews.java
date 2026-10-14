package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementCycleViews {
    private RemeasurementCycleViews() {}

    public static RemeasurementCycleView toRemeasurementCycleView(RemeasurementCycle item) {
        return new RemeasurementCycleView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getContactEmail(),
                Text.truncate(item.getSource(), 80),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementCycleView> toRemeasurementCycleViews(List<RemeasurementCycle> items) {
        List<RemeasurementCycleView> views = new ArrayList<>();
        for (RemeasurementCycle item : items) {
            views.add(toRemeasurementCycleView(item));
        }
        return views;
    }

    public static double sumRemeasurementCycleView(RemeasurementCycleView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedBudget + parsedCeiling + (double) parsedCapacity;
    }
}
