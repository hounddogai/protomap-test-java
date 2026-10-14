package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainAssignment item = ApprovalChainAssignments.newApprovalChainAssignment("code-820", "title-300");
        ApprovalChainAssignmentView view = ApprovalChainAssignmentViews.toApprovalChainAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainAssignmentViews.toApprovalChainAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
