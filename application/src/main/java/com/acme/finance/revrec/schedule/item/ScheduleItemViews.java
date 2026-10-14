package com.acme.finance.revrec.schedule.item;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleItemViews {
    private ScheduleItemViews() {}

    public static ScheduleItemView toScheduleItemView(ScheduleItem item) {
        return new ScheduleItemView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleItemView> toScheduleItemViews(List<ScheduleItem> items) {
        List<ScheduleItemView> views = new ArrayList<>();
        for (ScheduleItem item : items) {
            views.add(toScheduleItemView(item));
        }
        return views;
    }

    public static double sumScheduleItemView(ScheduleItemView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedBatchSize + (double) parsedTenorDays + (double) parsedDurationMinutes;
    }
}
