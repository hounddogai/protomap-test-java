package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictForecastDraftViews {
    private StrictForecastDraftViews() {}

    public static StrictForecastDraftView toStrictForecastDraftView(StrictForecastDraft item) {
        return new StrictForecastDraftView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                item.getOwnerId(),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictForecastDraftView> toStrictForecastDraftViews(List<StrictForecastDraft> items) {
        List<StrictForecastDraftView> views = new ArrayList<>();
        for (StrictForecastDraft item : items) {
            views.add(toStrictForecastDraftView(item));
        }
        return views;
    }

    public static double sumStrictForecastDraftView(StrictForecastDraftView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedBookingDate + parsedMinimum + parsedAmount;
    }
}
