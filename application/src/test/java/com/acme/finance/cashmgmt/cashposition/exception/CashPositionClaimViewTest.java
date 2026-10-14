package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionClaim item = CashPositionClaims.newCashPositionClaim("code-586", "label-164");
        CashPositionClaimView view = CashPositionClaimViews.toCashPositionClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionClaimViews.toCashPositionClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
