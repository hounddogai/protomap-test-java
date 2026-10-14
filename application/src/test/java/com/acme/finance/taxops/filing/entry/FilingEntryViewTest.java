package com.acme.finance.taxops.filing.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingEntry item = FilingEntries.newFilingEntry("code-375", "title-482");
        FilingEntryView view = FilingEntryViews.toFilingEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingEntryViews.toFilingEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
