package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveApprovalChainThreshold item = AdaptiveApprovalChainThresholds.newAdaptiveApprovalChainThreshold("code-659", "name-978");
        AdaptiveApprovalChainThresholdView view = AdaptiveApprovalChainThresholdViews.toAdaptiveApprovalChainThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveApprovalChainThresholdViews.toAdaptiveApprovalChainThresholdViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
