package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainSnapshot item = ApprovalChainSnapshots.newApprovalChainSnapshot("code-61", "label-777");
        ApprovalChainSnapshotView view = ApprovalChainSnapshotViews.toApprovalChainSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainSnapshotViews.toApprovalChainSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
