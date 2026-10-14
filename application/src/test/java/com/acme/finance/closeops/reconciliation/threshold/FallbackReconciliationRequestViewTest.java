package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackReconciliationRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackReconciliationRequest item = FallbackReconciliationRequests.newFallbackReconciliationRequest("code-408", "title-358");
        FallbackReconciliationRequestView view = FallbackReconciliationRequestViews.toFallbackReconciliationRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackReconciliationRequestViews.toFallbackReconciliationRequestViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
