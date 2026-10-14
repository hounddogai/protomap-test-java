package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveReceiptRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveReceiptRequest item = AdaptiveReceiptRequests.newAdaptiveReceiptRequest("code-424", "name-407");
        AdaptiveReceiptRequestView view = AdaptiveReceiptRequestViews.toAdaptiveReceiptRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveReceiptRequestViews.toAdaptiveReceiptRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
