package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedSpendLimitMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedSpendLimitMilestone item = CappedSpendLimitMilestones.newCappedSpendLimitMilestone("code-692", "label-931");
        CappedSpendLimitMilestoneView view = CappedSpendLimitMilestoneViews.toCappedSpendLimitMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedSpendLimitMilestoneViews.toCappedSpendLimitMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
