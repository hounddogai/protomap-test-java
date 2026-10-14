package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalJournalForecastViews {
    private RegionalJournalForecastViews() {}

    public static RegionalJournalForecastView toRegionalJournalForecastView(RegionalJournalForecast item) {
        return new RegionalJournalForecastView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getValueDate()),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalJournalForecastView> toRegionalJournalForecastViews(List<RegionalJournalForecast> items) {
        List<RegionalJournalForecastView> views = new ArrayList<>();
        for (RegionalJournalForecast item : items) {
            views.add(toRegionalJournalForecastView(item));
        }
        return views;
    }

    public static double sumRegionalJournalForecastView(RegionalJournalForecastView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedRetries + (double) parsedWindowDays + (double) parsedValueDate;
    }
}
