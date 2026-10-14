package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleRollupViews {
    private ScheduleRollupViews() {}

    public static ScheduleRollupView toScheduleRollupView(ScheduleRollup item) {
        return new ScheduleRollupView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                item.getCountry(),
                item.getSegment(),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getOwnerId(), 40),
                Text.truncate(item.getFiscalPeriod(), 120),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getDurationMinutes()),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleRollupView> toScheduleRollupViews(List<ScheduleRollup> items) {
        List<ScheduleRollupView> views = new ArrayList<>();
        for (ScheduleRollup item : items) {
            views.add(toScheduleRollupView(item));
        }
        return views;
    }

    public static double sumScheduleRollupView(ScheduleRollupView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return (double) parsedStartsAt + (double) parsedBookingDate + (double) parsedExpiresAt;
    }
}
