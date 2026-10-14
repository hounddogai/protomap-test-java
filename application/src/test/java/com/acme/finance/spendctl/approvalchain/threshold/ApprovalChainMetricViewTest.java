package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainMetric item = ApprovalChainMetrics.newApprovalChainMetric("code-868", "title-578");
        ApprovalChainMetricView view = ApprovalChainMetricViews.toApprovalChainMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainMetricViews.toApprovalChainMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
