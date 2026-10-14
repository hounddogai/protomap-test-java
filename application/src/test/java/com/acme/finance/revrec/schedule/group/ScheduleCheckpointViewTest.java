package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleCheckpoint item = ScheduleCheckpoints.newScheduleCheckpoint("code-373", "label-819");
        ScheduleCheckpointView view = ScheduleCheckpointViews.toScheduleCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleCheckpointViews.toScheduleCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
