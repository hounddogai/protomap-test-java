package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedApprovalChainAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedApprovalChainAssignment item = BatchedApprovalChainAssignments.newBatchedApprovalChainAssignment("code-454", "name-292");
        BatchedApprovalChainAssignmentView view = BatchedApprovalChainAssignmentViews.toBatchedApprovalChainAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedApprovalChainAssignmentViews.toBatchedApprovalChainAssignmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
