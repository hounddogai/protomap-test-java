package com.acme.finance.fpna.variance.variancemanifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceScheduleViews {
    private VarianceScheduleViews() {}

    public static VarianceScheduleView toVarianceScheduleView(VarianceSchedule item) {
        return new VarianceScheduleView(
                item.getCode(),
                item.getTitle(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getTimezone(),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceScheduleView> toVarianceScheduleViews(List<VarianceSchedule> items) {
        List<VarianceScheduleView> views = new ArrayList<>();
        for (VarianceSchedule item : items) {
            views.add(toVarianceScheduleView(item));
        }
        return views;
    }

    public static double sumVarianceScheduleView(VarianceScheduleView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        return parsedMinimum + parsedMaximum + (double) parsedCreatedAt;
    }
}
