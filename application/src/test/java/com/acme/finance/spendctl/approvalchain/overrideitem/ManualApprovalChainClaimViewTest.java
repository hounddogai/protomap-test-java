package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualApprovalChainClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualApprovalChainClaim item = ManualApprovalChainClaims.newManualApprovalChainClaim("code-251", "name-505");
        ManualApprovalChainClaimView view = ManualApprovalChainClaimViews.toManualApprovalChainClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualApprovalChainClaimViews.toManualApprovalChainClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
