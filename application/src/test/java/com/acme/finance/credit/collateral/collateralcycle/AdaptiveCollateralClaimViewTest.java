package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveCollateralClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveCollateralClaim item = AdaptiveCollateralClaims.newAdaptiveCollateralClaim("code-299", "title-869");
        AdaptiveCollateralClaimView view = AdaptiveCollateralClaimViews.toAdaptiveCollateralClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveCollateralClaimViews.toAdaptiveCollateralClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
