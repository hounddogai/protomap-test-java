package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalDraftViews {
    private JournalDraftViews() {}

    public static JournalDraftView toJournalDraftView(JournalDraft item) {
        return new JournalDraftView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalDraftView> toJournalDraftViews(List<JournalDraft> items) {
        List<JournalDraftView> views = new ArrayList<>();
        for (JournalDraft item : items) {
            views.add(toJournalDraftView(item));
        }
        return views;
    }

    public static double sumJournalDraftView(JournalDraftView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedMaximum + (double) parsedEndsAt + parsedFloorValue;
    }
}
