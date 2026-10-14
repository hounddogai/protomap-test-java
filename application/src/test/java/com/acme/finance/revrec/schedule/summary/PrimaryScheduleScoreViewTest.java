package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryScheduleScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryScheduleScore item = PrimaryScheduleScores.newPrimaryScheduleScore("code-535", "name-817");
        PrimaryScheduleScoreView view = PrimaryScheduleScoreViews.toPrimaryScheduleScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryScheduleScoreViews.toPrimaryScheduleScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
