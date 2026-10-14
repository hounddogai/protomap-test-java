package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainPlan item = ApprovalChainPlans.newApprovalChainPlan("code-925", "title-985");
        ApprovalChainPlanView view = ApprovalChainPlanViews.toApprovalChainPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainPlanViews.toApprovalChainPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
