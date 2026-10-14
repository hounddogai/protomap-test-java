package com.acme.finance.closeops.journal.journalpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictJournalPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictJournalPreference item = StrictJournalPreferences.newStrictJournalPreference("code-28", "title-707");
        StrictJournalPreferenceView view = StrictJournalPreferenceViews.toStrictJournalPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictJournalPreferenceViews.toStrictJournalPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
