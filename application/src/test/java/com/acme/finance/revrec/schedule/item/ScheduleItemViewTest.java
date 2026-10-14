package com.acme.finance.revrec.schedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleItemViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleItem item = ScheduleItems.newScheduleItem("code-306", "title-86");
        ScheduleItemView view = ScheduleItemViews.toScheduleItemView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleItemViews.toScheduleItemViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
