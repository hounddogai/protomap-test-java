package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionClaim item = DistributionClaims.newDistributionClaim("code-323", "name-291");
        DistributionClaimView view = DistributionClaimViews.toDistributionClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionClaimViews.toDistributionClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
