package com.acme.finance.taxops.filing.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingFilingEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingFilingEntry item = RollingFilingEntries.newRollingFilingEntry("code-262", "label-327");
        RollingFilingEntryView view = RollingFilingEntryViews.toRollingFilingEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingFilingEntryViews.toRollingFilingEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
