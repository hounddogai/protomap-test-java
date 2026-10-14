package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingAccrualClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingAccrualClaim item = RollingAccrualClaims.newRollingAccrualClaim("code-549", "name-184");
        RollingAccrualClaimView view = RollingAccrualClaimViews.toRollingAccrualClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingAccrualClaimViews.toRollingAccrualClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
