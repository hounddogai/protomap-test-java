package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainCheckpoint item = ApprovalChainCheckpoints.newApprovalChainCheckpoint("code-791", "name-166");
        ApprovalChainCheckpointView view = ApprovalChainCheckpointViews.toApprovalChainCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainCheckpointViews.toApprovalChainCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
