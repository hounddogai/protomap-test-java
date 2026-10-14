package com.acme.finance.closeops.journal.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalPreferenceViews {
    private JournalPreferenceViews() {}

    public static JournalPreferenceView toJournalPreferenceView(JournalPreference item) {
        return new JournalPreferenceView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getRegion(), 40),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getNotes(), 40),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalPreferenceView> toJournalPreferenceViews(List<JournalPreference> items) {
        List<JournalPreferenceView> views = new ArrayList<>();
        for (JournalPreference item : items) {
            views.add(toJournalPreferenceView(item));
        }
        return views;
    }

    public static double sumJournalPreferenceView(JournalPreferenceView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedExpiresAt;
    }
}
