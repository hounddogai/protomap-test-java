package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredFilingEntryViews {
    private TieredFilingEntryViews() {}

    public static TieredFilingEntryView toTieredFilingEntryView(TieredFilingEntry item) {
        return new TieredFilingEntryView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getLimit()),
                String.valueOf(item.isVisible()),
                item.getGlAccount(),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredFilingEntryView> toTieredFilingEntryViews(List<TieredFilingEntry> items) {
        List<TieredFilingEntryView> views = new ArrayList<>();
        for (TieredFilingEntry item : items) {
            views.add(toTieredFilingEntryView(item));
        }
        return views;
    }

    public static double sumTieredFilingEntryView(TieredFilingEntryView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedLimit + (double) parsedBatchSize;
    }
}
