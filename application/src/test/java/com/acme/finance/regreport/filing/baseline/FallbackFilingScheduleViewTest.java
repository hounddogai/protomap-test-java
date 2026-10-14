package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackFilingScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackFilingSchedule item = FallbackFilingSchedules.newFallbackFilingSchedule("code-923", "name-725");
        FallbackFilingScheduleView view = FallbackFilingScheduleViews.toFallbackFilingScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackFilingScheduleViews.toFallbackFilingScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
