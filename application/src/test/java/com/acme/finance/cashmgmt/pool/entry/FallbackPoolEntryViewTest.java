package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackPoolEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackPoolEntry item = FallbackPoolEntries.newFallbackPoolEntry("code-161", "label-302");
        FallbackPoolEntryView view = FallbackPoolEntryViews.toFallbackPoolEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackPoolEntryViews.toFallbackPoolEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
