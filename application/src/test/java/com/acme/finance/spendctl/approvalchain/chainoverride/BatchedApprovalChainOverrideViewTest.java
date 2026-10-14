package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedApprovalChainOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedApprovalChainOverride item = BatchedApprovalChainOverrides.newBatchedApprovalChainOverride("code-34", "title-861");
        BatchedApprovalChainOverrideView view = BatchedApprovalChainOverrideViews.toBatchedApprovalChainOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedApprovalChainOverrideViews.toBatchedApprovalChainOverrideViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
