package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementSegmentViews {
    private RemeasurementSegmentViews() {}

    public static RemeasurementSegmentView toRemeasurementSegmentView(RemeasurementSegment item) {
        return new RemeasurementSegmentView(
                item.getCode(),
                item.getTitle(),
                item.getDescription(),
                Text.truncate(item.getCurrency(), 120),
                item.getExternalRef(),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementSegmentView> toRemeasurementSegmentViews(List<RemeasurementSegment> items) {
        List<RemeasurementSegmentView> views = new ArrayList<>();
        for (RemeasurementSegment item : items) {
            views.add(toRemeasurementSegmentView(item));
        }
        return views;
    }

    public static double sumRemeasurementSegmentView(RemeasurementSegmentView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedUpdatedAt;
    }
}
