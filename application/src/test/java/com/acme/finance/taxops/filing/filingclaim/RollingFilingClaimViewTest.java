package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingFilingClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingFilingClaim item = RollingFilingClaims.newRollingFilingClaim("code-865", "label-1");
        RollingFilingClaimView view = RollingFilingClaimViews.toRollingFilingClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingFilingClaimViews.toRollingFilingClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
