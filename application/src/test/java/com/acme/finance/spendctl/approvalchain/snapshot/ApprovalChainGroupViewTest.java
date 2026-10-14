package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainGroup item = ApprovalChainGroups.newApprovalChainGroup("code-933", "title-193");
        ApprovalChainGroupView view = ApprovalChainGroupViews.toApprovalChainGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainGroupViews.toApprovalChainGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
