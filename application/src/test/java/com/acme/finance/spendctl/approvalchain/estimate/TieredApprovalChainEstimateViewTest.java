package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredApprovalChainEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredApprovalChainEstimate item = TieredApprovalChainEstimates.newTieredApprovalChainEstimate("code-820", "title-865");
        TieredApprovalChainEstimateView view = TieredApprovalChainEstimateViews.toTieredApprovalChainEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredApprovalChainEstimateViews.toTieredApprovalChainEstimateViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
