package com.acme.finance.spendctl.approvalchain.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainQuota item = ApprovalChainQuotas.newApprovalChainQuota("code-343", "title-571");
        ApprovalChainQuotaView view = ApprovalChainQuotaViews.toApprovalChainQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainQuotaViews.toApprovalChainQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
