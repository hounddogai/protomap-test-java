package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyScheduleTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyScheduleTarget item = LegacyScheduleTargets.newLegacyScheduleTarget("code-152", "name-513");
        LegacyScheduleTargetView view = LegacyScheduleTargetViews.toLegacyScheduleTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyScheduleTargetViews.toLegacyScheduleTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
