package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SchedulePolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SchedulePolicy item = SchedulePolicies.newSchedulePolicy("code-379", "name-862");
        SchedulePolicyView view = SchedulePolicyViews.toSchedulePolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SchedulePolicyViews.toSchedulePolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
