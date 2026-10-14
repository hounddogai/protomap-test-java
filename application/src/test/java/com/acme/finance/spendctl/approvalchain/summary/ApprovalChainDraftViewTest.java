package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainDraft item = ApprovalChainDrafts.newApprovalChainDraft("code-517", "title-412");
        ApprovalChainDraftView view = ApprovalChainDraftViews.toApprovalChainDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainDraftViews.toApprovalChainDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
