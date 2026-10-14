package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalSweepGroupViews {
    private SeasonalSweepGroupViews() {}

    public static SeasonalSweepGroupView toSeasonalSweepGroupView(SeasonalSweepGroup item) {
        return new SeasonalSweepGroupView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalSweepGroupView> toSeasonalSweepGroupViews(List<SeasonalSweepGroup> items) {
        List<SeasonalSweepGroupView> views = new ArrayList<>();
        for (SeasonalSweepGroup item : items) {
            views.add(toSeasonalSweepGroupView(item));
        }
        return views;
    }

    public static double sumSeasonalSweepGroupView(SeasonalSweepGroupView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedLimit + (double) parsedCreatedAt + (double) parsedBookingDate;
    }
}
