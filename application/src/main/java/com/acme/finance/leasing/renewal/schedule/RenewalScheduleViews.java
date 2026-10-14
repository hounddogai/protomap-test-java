package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalScheduleViews {
    private RenewalScheduleViews() {}

    public static RenewalScheduleView toRenewalScheduleView(RenewalSchedule item) {
        return new RenewalScheduleView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getSummary(),
                item.getCurrency(),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getChannel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalScheduleView> toRenewalScheduleViews(List<RenewalSchedule> items) {
        List<RenewalScheduleView> views = new ArrayList<>();
        for (RenewalSchedule item : items) {
            views.add(toRenewalScheduleView(item));
        }
        return views;
    }

    public static double sumRenewalScheduleView(RenewalScheduleView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedWeight + (double) parsedDurationMinutes + parsedScore;
    }
}
