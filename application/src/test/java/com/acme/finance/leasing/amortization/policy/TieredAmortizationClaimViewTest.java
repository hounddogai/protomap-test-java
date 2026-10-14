package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredAmortizationClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredAmortizationClaim item = TieredAmortizationClaims.newTieredAmortizationClaim("code-462", "title-53");
        TieredAmortizationClaimView view = TieredAmortizationClaimViews.toTieredAmortizationClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredAmortizationClaimViews.toTieredAmortizationClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
