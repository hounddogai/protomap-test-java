package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleTargetViews {
    private ScheduleTargetViews() {}

    public static ScheduleTargetView toScheduleTargetView(ScheduleTarget item) {
        return new ScheduleTargetView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleTargetView> toScheduleTargetViews(List<ScheduleTarget> items) {
        List<ScheduleTargetView> views = new ArrayList<>();
        for (ScheduleTarget item : items) {
            views.add(toScheduleTargetView(item));
        }
        return views;
    }

    public static double sumScheduleTargetView(ScheduleTargetView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedCreatedAt + parsedInterestRate + parsedRatio;
    }
}
