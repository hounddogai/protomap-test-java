package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalFundClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalFundClaim item = RegionalFundClaims.newRegionalFundClaim("code-935", "title-950");
        RegionalFundClaimView view = RegionalFundClaimViews.toRegionalFundClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalFundClaimViews.toRegionalFundClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
