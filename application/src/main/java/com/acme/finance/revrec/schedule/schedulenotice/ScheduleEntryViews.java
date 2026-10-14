package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleEntryViews {
    private ScheduleEntryViews() {}

    public static ScheduleEntryView toScheduleEntryView(ScheduleEntry item) {
        return new ScheduleEntryView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getUpdatedAt()),
                Text.truncate(item.getExternalRef(), 64),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleEntryView> toScheduleEntryViews(List<ScheduleEntry> items) {
        List<ScheduleEntryView> views = new ArrayList<>();
        for (ScheduleEntry item : items) {
            views.add(toScheduleEntryView(item));
        }
        return views;
    }

    public static double sumScheduleEntryView(ScheduleEntryView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        double parsedExposure = Double.parseDouble(view.exposureText());
        return (double) parsedDurationMinutes + (double) parsedUpdatedAt + parsedExposure;
    }
}
