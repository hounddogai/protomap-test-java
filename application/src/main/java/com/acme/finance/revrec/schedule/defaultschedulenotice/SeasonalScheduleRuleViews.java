package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalScheduleRuleViews {
    private SeasonalScheduleRuleViews() {}

    public static SeasonalScheduleRuleView toSeasonalScheduleRuleView(SeasonalScheduleRule item) {
        return new SeasonalScheduleRuleView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalScheduleRuleView> toSeasonalScheduleRuleViews(List<SeasonalScheduleRule> items) {
        List<SeasonalScheduleRuleView> views = new ArrayList<>();
        for (SeasonalScheduleRule item : items) {
            views.add(toSeasonalScheduleRuleView(item));
        }
        return views;
    }

    public static double sumSeasonalScheduleRuleView(SeasonalScheduleRuleView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedBookingDate + parsedExposure;
    }
}
