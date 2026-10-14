package com.acme.finance.closeops.accrual.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualClaim item = AccrualClaims.newAccrualClaim("code-151", "label-404");
        AccrualClaimView view = AccrualClaimViews.toAccrualClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualClaimViews.toAccrualClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
