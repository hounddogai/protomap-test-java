package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class JournalManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        JournalManifest item = JournalManifests.newJournalManifest("code-531", "name-350");
        JournalManifestView view = JournalManifestViews.toJournalManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, JournalManifestViews.toJournalManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
