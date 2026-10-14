package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyStatutoryReturnEntry item = LegacyStatutoryReturnEntries.newLegacyStatutoryReturnEntry("code-750", "title-90");
        LegacyStatutoryReturnEntryView view = LegacyStatutoryReturnEntryViews.toLegacyStatutoryReturnEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyStatutoryReturnEntryViews.toLegacyStatutoryReturnEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
