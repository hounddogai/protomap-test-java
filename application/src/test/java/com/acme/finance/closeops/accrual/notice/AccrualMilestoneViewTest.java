package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualMilestone item = AccrualMilestones.newAccrualMilestone("code-807", "label-217");
        AccrualMilestoneView view = AccrualMilestoneViews.toAccrualMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualMilestoneViews.toAccrualMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
