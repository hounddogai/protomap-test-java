package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledScheduleRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledScheduleRule item = ScheduledScheduleRules.newScheduledScheduleRule("code-827", "name-539");
        ScheduledScheduleRuleView view = ScheduledScheduleRuleViews.toScheduledScheduleRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledScheduleRuleViews.toScheduledScheduleRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
