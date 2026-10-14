package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementSchedule item = RemeasurementSchedules.newRemeasurementSchedule("code-852", "title-599");
        RemeasurementScheduleView view = RemeasurementScheduleViews.toRemeasurementScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementScheduleViews.toRemeasurementScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
