package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SchedulePreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SchedulePreference item = SchedulePreferences.newSchedulePreference("code-65", "title-399");
        SchedulePreferenceView view = SchedulePreferenceViews.toSchedulePreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SchedulePreferenceViews.toSchedulePreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
