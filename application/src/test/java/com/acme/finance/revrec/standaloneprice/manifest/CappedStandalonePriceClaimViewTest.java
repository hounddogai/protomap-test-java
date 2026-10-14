package com.acme.finance.revrec.standaloneprice.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedStandalonePriceClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedStandalonePriceClaim item = CappedStandalonePriceClaims.newCappedStandalonePriceClaim("code-628", "name-724");
        CappedStandalonePriceClaimView view = CappedStandalonePriceClaimViews.toCappedStandalonePriceClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedStandalonePriceClaimViews.toCappedStandalonePriceClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
