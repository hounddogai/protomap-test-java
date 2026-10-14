package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalAllocationEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalAllocationEntry item = GlobalAllocationEntries.newGlobalAllocationEntry("code-947", "name-612");
        GlobalAllocationEntryView view = GlobalAllocationEntryViews.toGlobalAllocationEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalAllocationEntryViews.toGlobalAllocationEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
