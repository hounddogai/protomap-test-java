package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainDigest item = ApprovalChainDigests.newApprovalChainDigest("code-707", "label-445");
        ApprovalChainDigestView view = ApprovalChainDigestViews.toApprovalChainDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainDigestViews.toApprovalChainDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
