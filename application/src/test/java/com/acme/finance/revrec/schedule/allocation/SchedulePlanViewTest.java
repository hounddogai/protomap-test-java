package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SchedulePlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SchedulePlan item = SchedulePlans.newSchedulePlan("code-103", "name-3");
        SchedulePlanView view = SchedulePlanViews.toSchedulePlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SchedulePlanViews.toSchedulePlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
