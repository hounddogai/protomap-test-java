package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionScheduleViews {
    private SubmissionScheduleViews() {}

    public static SubmissionScheduleView toSubmissionScheduleView(SubmissionSchedule item) {
        return new SubmissionScheduleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionScheduleView> toSubmissionScheduleViews(List<SubmissionSchedule> items) {
        List<SubmissionScheduleView> views = new ArrayList<>();
        for (SubmissionSchedule item : items) {
            views.add(toSubmissionScheduleView(item));
        }
        return views;
    }

    public static double sumSubmissionScheduleView(SubmissionScheduleView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedMaximum + parsedBudget;
    }
}
