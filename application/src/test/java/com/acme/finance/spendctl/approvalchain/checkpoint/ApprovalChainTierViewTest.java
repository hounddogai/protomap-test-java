package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainTier item = ApprovalChainTiers.newApprovalChainTier("code-944", "title-651");
        ApprovalChainTierView view = ApprovalChainTierViews.toApprovalChainTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainTierViews.toApprovalChainTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
