package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleGroup item = ScheduleGroups.newScheduleGroup("code-51", "label-230");
        ScheduleGroupView view = ScheduleGroupViews.toScheduleGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleGroupViews.toScheduleGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
