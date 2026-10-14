package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultScheduleMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultScheduleMilestone item = DefaultScheduleMilestones.newDefaultScheduleMilestone("code-350", "label-486");
        DefaultScheduleMilestoneView view = DefaultScheduleMilestoneViews.toDefaultScheduleMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultScheduleMilestoneViews.toDefaultScheduleMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
