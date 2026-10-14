package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyCapitalCallForecastViews {
    private LegacyCapitalCallForecastViews() {}

    public static LegacyCapitalCallForecastView toLegacyCapitalCallForecastView(LegacyCapitalCallForecast item) {
        return new LegacyCapitalCallForecastView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Text.truncate(item.getReviewer(), 64),
                Integer.toString(item.getBookingDate()),
                item.getCurrency(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getEntityCode(), 40),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getTimezone(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyCapitalCallForecastView> toLegacyCapitalCallForecastViews(List<LegacyCapitalCallForecast> items) {
        List<LegacyCapitalCallForecastView> views = new ArrayList<>();
        for (LegacyCapitalCallForecast item : items) {
            views.add(toLegacyCapitalCallForecastView(item));
        }
        return views;
    }

    public static double sumLegacyCapitalCallForecastView(LegacyCapitalCallForecastView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        int parsedRetries = Integer.parseInt(view.retriesText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedBookingDate + (double) parsedRetries + (double) parsedWindowDays;
    }
}
