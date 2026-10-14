package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalForecastViews {
    private JournalForecastViews() {}

    public static JournalForecastView toJournalForecastView(JournalForecast item) {
        return new JournalForecastView(
                item.getCode(),
                item.getName(),
                item.getRegion(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalForecastView> toJournalForecastViews(List<JournalForecast> items) {
        List<JournalForecastView> views = new ArrayList<>();
        for (JournalForecast item : items) {
            views.add(toJournalForecastView(item));
        }
        return views;
    }

    public static double sumJournalForecastView(JournalForecastView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedVersion + (double) parsedBatchSize;
    }
}
