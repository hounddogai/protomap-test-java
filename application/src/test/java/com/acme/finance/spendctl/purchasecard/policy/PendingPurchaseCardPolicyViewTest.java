package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingPurchaseCardPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingPurchaseCardPolicy item = PendingPurchaseCardPolicies.newPendingPurchaseCardPolicy("code-173", "label-473");
        PendingPurchaseCardPolicyView view = PendingPurchaseCardPolicyViews.toPendingPurchaseCardPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingPurchaseCardPolicyViews.toPendingPurchaseCardPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
