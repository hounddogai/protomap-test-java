package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictJournalPreferenceViews {
    private StrictJournalPreferenceViews() {}

    public static StrictJournalPreferenceView toStrictJournalPreferenceView(StrictJournalPreference item) {
        return new StrictJournalPreferenceView(
                item.getCode(),
                item.getTitle(),
                item.getCurrency(),
                Integer.toString(item.getWindowDays()),
                item.getUnit(),
                Text.truncate(item.getChannel(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictJournalPreferenceView> toStrictJournalPreferenceViews(List<StrictJournalPreference> items) {
        List<StrictJournalPreferenceView> views = new ArrayList<>();
        for (StrictJournalPreference item : items) {
            views.add(toStrictJournalPreferenceView(item));
        }
        return views;
    }

    public static double sumStrictJournalPreferenceView(StrictJournalPreferenceView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        return (double) parsedWindowDays;
    }
}
