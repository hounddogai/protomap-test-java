package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryApprovalChainAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryApprovalChainAssignment item = PrimaryApprovalChainAssignments.newPrimaryApprovalChainAssignment("code-70", "label-880");
        PrimaryApprovalChainAssignmentView view = PrimaryApprovalChainAssignmentViews.toPrimaryApprovalChainAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryApprovalChainAssignmentViews.toPrimaryApprovalChainAssignmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
