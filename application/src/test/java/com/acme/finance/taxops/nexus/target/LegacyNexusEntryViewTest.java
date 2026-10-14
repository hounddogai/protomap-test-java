package com.acme.finance.taxops.nexus.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyNexusEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyNexusEntry item = LegacyNexusEntries.newLegacyNexusEntry("code-73", "title-415");
        LegacyNexusEntryView view = LegacyNexusEntryViews.toLegacyNexusEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyNexusEntryViews.toLegacyNexusEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
