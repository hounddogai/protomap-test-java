package com.acme.finance.cashmgmt.pool.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PoolClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PoolClaim item = PoolClaims.newPoolClaim("code-446", "label-424");
        PoolClaimView view = PoolClaimViews.toPoolClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PoolClaimViews.toPoolClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
