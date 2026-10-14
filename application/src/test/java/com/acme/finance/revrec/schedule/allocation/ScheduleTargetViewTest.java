package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleTarget item = ScheduleTargets.newScheduleTarget("code-732", "name-735");
        ScheduleTargetView view = ScheduleTargetViews.toScheduleTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleTargetViews.toScheduleTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
