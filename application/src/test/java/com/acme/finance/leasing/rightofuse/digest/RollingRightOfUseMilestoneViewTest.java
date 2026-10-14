package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingRightOfUseMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingRightOfUseMilestone item = RollingRightOfUseMilestones.newRollingRightOfUseMilestone("code-985", "label-481");
        RollingRightOfUseMilestoneView view = RollingRightOfUseMilestoneViews.toRollingRightOfUseMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingRightOfUseMilestoneViews.toRollingRightOfUseMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
