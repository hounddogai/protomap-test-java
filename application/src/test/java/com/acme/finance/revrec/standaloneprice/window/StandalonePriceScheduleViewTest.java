package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceSchedule item = StandalonePriceSchedules.newStandalonePriceSchedule("code-544", "title-493");
        StandalonePriceScheduleView view = StandalonePriceScheduleViews.toStandalonePriceScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceScheduleViews.toStandalonePriceScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
