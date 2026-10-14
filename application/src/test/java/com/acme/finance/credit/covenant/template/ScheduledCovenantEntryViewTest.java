package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledCovenantEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledCovenantEntry item = ScheduledCovenantEntries.newScheduledCovenantEntry("code-618", "title-597");
        ScheduledCovenantEntryView view = ScheduledCovenantEntryViews.toScheduledCovenantEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledCovenantEntryViews.toScheduledCovenantEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
