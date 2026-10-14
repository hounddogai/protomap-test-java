package com.acme.finance.investor.nav.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavClaim item = NavClaims.newNavClaim("code-895", "name-390");
        NavClaimView view = NavClaimViews.toNavClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavClaimViews.toNavClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
