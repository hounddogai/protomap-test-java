package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReceiptClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReceiptClaim item = ReceiptClaims.newReceiptClaim("code-530", "title-399");
        ReceiptClaimView view = ReceiptClaimViews.toReceiptClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReceiptClaimViews.toReceiptClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
