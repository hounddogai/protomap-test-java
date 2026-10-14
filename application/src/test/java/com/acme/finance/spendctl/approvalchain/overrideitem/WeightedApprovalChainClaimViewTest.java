package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedApprovalChainClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedApprovalChainClaim item = WeightedApprovalChainClaims.newWeightedApprovalChainClaim("code-127", "title-85");
        WeightedApprovalChainClaimView view = WeightedApprovalChainClaimViews.toWeightedApprovalChainClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedApprovalChainClaimViews.toWeightedApprovalChainClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
