package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseMilestone item = RightOfUseMilestones.newRightOfUseMilestone("code-706", "title-480");
        RightOfUseMilestoneView view = RightOfUseMilestoneViews.toRightOfUseMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseMilestoneViews.toRightOfUseMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
