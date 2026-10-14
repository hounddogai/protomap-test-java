package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualSchedule item = AccrualSchedules.newAccrualSchedule("code-264", "title-113");
        AccrualScheduleView view = AccrualScheduleViews.toAccrualScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualScheduleViews.toAccrualScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
