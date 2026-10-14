package com.acme.finance.leasing.remeasurement.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedRemeasurementScheduleViews {
    private CappedRemeasurementScheduleViews() {}

    public static CappedRemeasurementScheduleView toCappedRemeasurementScheduleView(CappedRemeasurementSchedule item) {
        return new CappedRemeasurementScheduleView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedRemeasurementScheduleView> toCappedRemeasurementScheduleViews(List<CappedRemeasurementSchedule> items) {
        List<CappedRemeasurementScheduleView> views = new ArrayList<>();
        for (CappedRemeasurementSchedule item : items) {
            views.add(toCappedRemeasurementScheduleView(item));
        }
        return views;
    }

    public static double sumCappedRemeasurementScheduleView(CappedRemeasurementScheduleView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedVersion + (double) parsedDurationMinutes + (double) parsedPriority;
    }
}
