package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackWithholdingClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackWithholdingClaim item = FallbackWithholdingClaims.newFallbackWithholdingClaim("code-701", "name-286");
        FallbackWithholdingClaimView view = FallbackWithholdingClaimViews.toFallbackWithholdingClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackWithholdingClaimViews.toFallbackWithholdingClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
