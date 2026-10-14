package com.acme.finance.leasing.remeasurement.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedRemeasurementScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedRemeasurementSchedule item = CappedRemeasurementSchedules.newCappedRemeasurementSchedule("code-458", "title-890");
        CappedRemeasurementScheduleView view = CappedRemeasurementScheduleViews.toCappedRemeasurementScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedRemeasurementScheduleViews.toCappedRemeasurementScheduleViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
