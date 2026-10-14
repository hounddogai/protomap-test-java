package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedJournalPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedJournalPreference item = WeightedJournalPreferences.newWeightedJournalPreference("code-561", "name-60");
        WeightedJournalPreferenceView view = WeightedJournalPreferenceViews.toWeightedJournalPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedJournalPreferenceViews.toWeightedJournalPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
