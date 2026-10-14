package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainMilestone item = ApprovalChainMilestones.newApprovalChainMilestone("code-514", "label-983");
        ApprovalChainMilestoneView view = ApprovalChainMilestoneViews.toApprovalChainMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainMilestoneViews.toApprovalChainMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
