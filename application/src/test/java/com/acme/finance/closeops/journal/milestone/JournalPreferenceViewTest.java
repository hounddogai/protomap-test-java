package com.acme.finance.closeops.journal.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class JournalPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        JournalPreference item = JournalPreferences.newJournalPreference("code-246", "label-644");
        JournalPreferenceView view = JournalPreferenceViews.toJournalPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, JournalPreferenceViews.toJournalPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
