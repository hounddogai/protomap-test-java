package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleEntry item = ScheduleEntries.newScheduleEntry("code-446", "title-692");
        ScheduleEntryView view = ScheduleEntryViews.toScheduleEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleEntryViews.toScheduleEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
