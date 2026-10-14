package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualScheduleRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualScheduleRule item = ManualScheduleRules.newManualScheduleRule("code-2", "name-165");
        ManualScheduleRuleView view = ManualScheduleRuleViews.toManualScheduleRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualScheduleRuleViews.toManualScheduleRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
