package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleScore item = ScheduleScores.newScheduleScore("code-272", "title-792");
        ScheduleScoreView view = ScheduleScoreViews.toScheduleScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleScoreViews.toScheduleScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
