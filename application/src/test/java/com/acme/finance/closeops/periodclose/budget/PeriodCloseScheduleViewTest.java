package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseSchedule item = PeriodCloseSchedules.newPeriodCloseSchedule("code-128", "name-812");
        PeriodCloseScheduleView view = PeriodCloseScheduleViews.toPeriodCloseScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseScheduleViews.toPeriodCloseScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
