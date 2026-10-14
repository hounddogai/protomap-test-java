package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalScheduleCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalScheduleCheckpoint item = RegionalScheduleCheckpoints.newRegionalScheduleCheckpoint("code-883", "title-803");
        RegionalScheduleCheckpointView view = RegionalScheduleCheckpointViews.toRegionalScheduleCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalScheduleCheckpointViews.toRegionalScheduleCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
