package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyPoolEntryViews {
    private LegacyPoolEntryViews() {}

    public static LegacyPoolEntryView toLegacyPoolEntryView(LegacyPoolEntry item) {
        return new LegacyPoolEntryView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getDescription(), 40),
                String.valueOf(item.isArchived()),
                item.getLedgerCode(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyPoolEntryView> toLegacyPoolEntryViews(List<LegacyPoolEntry> items) {
        List<LegacyPoolEntryView> views = new ArrayList<>();
        for (LegacyPoolEntry item : items) {
            views.add(toLegacyPoolEntryView(item));
        }
        return views;
    }

    public static double sumLegacyPoolEntryView(LegacyPoolEntryView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedDurationMinutes;
    }
}
