package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementSummaryViews {
    private RemeasurementSummaryViews() {}

    public static RemeasurementSummaryView toRemeasurementSummaryView(RemeasurementSummary item) {
        return new RemeasurementSummaryView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementSummaryView> toRemeasurementSummaryViews(List<RemeasurementSummary> items) {
        List<RemeasurementSummaryView> views = new ArrayList<>();
        for (RemeasurementSummary item : items) {
            views.add(toRemeasurementSummaryView(item));
        }
        return views;
    }

    public static double sumRemeasurementSummaryView(RemeasurementSummaryView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedScore + parsedFloorValue + (double) parsedSequence;
    }
}
