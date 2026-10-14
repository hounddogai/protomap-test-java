package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalCovenantNoticeViews {
    private SeasonalCovenantNoticeViews() {}

    public static SeasonalCovenantNoticeView toSeasonalCovenantNoticeView(SeasonalCovenantNotice item) {
        return new SeasonalCovenantNoticeView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalCovenantNoticeView> toSeasonalCovenantNoticeViews(List<SeasonalCovenantNotice> items) {
        List<SeasonalCovenantNoticeView> views = new ArrayList<>();
        for (SeasonalCovenantNotice item : items) {
            views.add(toSeasonalCovenantNoticeView(item));
        }
        return views;
    }

    public static double sumSeasonalCovenantNoticeView(SeasonalCovenantNoticeView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedDurationMinutes + parsedRate + (double) parsedBookingDate;
    }
}
