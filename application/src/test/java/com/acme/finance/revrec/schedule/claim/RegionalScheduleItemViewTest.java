package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalScheduleItemViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalScheduleItem item = RegionalScheduleItems.newRegionalScheduleItem("code-179", "label-820");
        RegionalScheduleItemView view = RegionalScheduleItemViews.toRegionalScheduleItemView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalScheduleItemViews.toRegionalScheduleItemViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
