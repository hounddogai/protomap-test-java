package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalLeaseScheduleViews {
    private SeasonalLeaseScheduleViews() {}

    public static SeasonalLeaseScheduleView toSeasonalLeaseScheduleView(SeasonalLeaseSchedule item) {
        return new SeasonalLeaseScheduleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getReviewer(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getGraceDays()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalLeaseScheduleView> toSeasonalLeaseScheduleViews(List<SeasonalLeaseSchedule> items) {
        List<SeasonalLeaseScheduleView> views = new ArrayList<>();
        for (SeasonalLeaseSchedule item : items) {
            views.add(toSeasonalLeaseScheduleView(item));
        }
        return views;
    }

    public static double sumSeasonalLeaseScheduleView(SeasonalLeaseScheduleView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedRate + (double) parsedRetries + (double) parsedGraceDays;
    }
}
