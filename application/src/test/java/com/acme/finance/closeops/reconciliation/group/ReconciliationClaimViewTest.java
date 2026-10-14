package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationClaim item = ReconciliationClaims.newReconciliationClaim("code-24", "label-818");
        ReconciliationClaimView view = ReconciliationClaimViews.toReconciliationClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationClaimViews.toReconciliationClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
