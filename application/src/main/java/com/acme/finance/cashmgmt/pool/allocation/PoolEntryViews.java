package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolEntryViews {
    private PoolEntryViews() {}

    public static PoolEntryView toPoolEntryView(PoolEntry item) {
        return new PoolEntryView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Text.truncate(item.getTitle(), 40),
                item.getNotes(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolEntryView> toPoolEntryViews(List<PoolEntry> items) {
        List<PoolEntryView> views = new ArrayList<>();
        for (PoolEntry item : items) {
            views.add(toPoolEntryView(item));
        }
        return views;
    }

    public static double sumPoolEntryView(PoolEntryView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedExposure + (double) parsedRetries;
    }
}
