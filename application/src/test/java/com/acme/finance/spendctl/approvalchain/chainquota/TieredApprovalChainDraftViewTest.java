package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredApprovalChainDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredApprovalChainDraft item = TieredApprovalChainDrafts.newTieredApprovalChainDraft("code-854", "label-964");
        TieredApprovalChainDraftView view = TieredApprovalChainDraftViews.toTieredApprovalChainDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredApprovalChainDraftViews.toTieredApprovalChainDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
