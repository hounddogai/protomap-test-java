package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredCovenantClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredCovenantClaim item = TieredCovenantClaims.newTieredCovenantClaim("code-435", "label-97");
        TieredCovenantClaimView view = TieredCovenantClaimViews.toTieredCovenantClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredCovenantClaimViews.toTieredCovenantClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
