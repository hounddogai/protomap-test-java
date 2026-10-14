package com.acme.finance.spendctl.approvalchain.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainAllocation item = ApprovalChainAllocations.newApprovalChainAllocation("code-106", "title-884");
        ApprovalChainAllocationView view = ApprovalChainAllocationViews.toApprovalChainAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainAllocationViews.toApprovalChainAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
