package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualScheduleViews {
    private AccrualScheduleViews() {}

    public static AccrualScheduleView toAccrualScheduleView(AccrualSchedule item) {
        return new AccrualScheduleView(
                item.getCode(),
                item.getTitle(),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualScheduleView> toAccrualScheduleViews(List<AccrualSchedule> items) {
        List<AccrualScheduleView> views = new ArrayList<>();
        for (AccrualSchedule item : items) {
            views.add(toAccrualScheduleView(item));
        }
        return views;
    }

    public static double sumAccrualScheduleView(AccrualScheduleView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedInterestRate + (double) parsedAttempts;
    }
}
