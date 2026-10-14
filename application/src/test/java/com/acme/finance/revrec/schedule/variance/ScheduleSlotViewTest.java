package com.acme.finance.revrec.schedule.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleSlot item = ScheduleSlots.newScheduleSlot("code-205", "name-870");
        ScheduleSlotView view = ScheduleSlotViews.toScheduleSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleSlotViews.toScheduleSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
