package com.acme.finance.taxops.nexus.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackNexusScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackNexusSchedule item = FallbackNexusSchedules.newFallbackNexusSchedule("code-19", "name-859");
        FallbackNexusScheduleView view = FallbackNexusScheduleViews.toFallbackNexusScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackNexusScheduleViews.toFallbackNexusScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
