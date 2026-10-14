package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyPoolEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyPoolEntry item = LegacyPoolEntries.newLegacyPoolEntry("code-288", "label-890");
        LegacyPoolEntryView view = LegacyPoolEntryViews.toLegacyPoolEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyPoolEntryViews.toLegacyPoolEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
