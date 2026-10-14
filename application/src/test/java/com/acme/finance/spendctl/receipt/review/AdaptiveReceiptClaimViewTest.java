package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveReceiptClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveReceiptClaim item = AdaptiveReceiptClaims.newAdaptiveReceiptClaim("code-261", "label-299");
        AdaptiveReceiptClaimView view = AdaptiveReceiptClaimViews.toAdaptiveReceiptClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveReceiptClaimViews.toAdaptiveReceiptClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
