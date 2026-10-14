package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingEntryViews {
    private FilingEntryViews() {}

    public static FilingEntryView toFilingEntryView(FilingEntry item) {
        return new FilingEntryView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getTimezone(),
                String.valueOf(item.isPinned()),
                item.getReviewer(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingEntryView> toFilingEntryViews(List<FilingEntry> items) {
        List<FilingEntryView> views = new ArrayList<>();
        for (FilingEntry item : items) {
            views.add(toFilingEntryView(item));
        }
        return views;
    }

    public static double sumFilingEntryView(FilingEntryView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedExpiresAt;
    }
}
