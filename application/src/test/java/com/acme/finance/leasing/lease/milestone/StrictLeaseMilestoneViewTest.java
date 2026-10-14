package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictLeaseMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictLeaseMilestone item = StrictLeaseMilestones.newStrictLeaseMilestone("code-984", "title-20");
        StrictLeaseMilestoneView view = StrictLeaseMilestoneViews.toStrictLeaseMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictLeaseMilestoneViews.toStrictLeaseMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
