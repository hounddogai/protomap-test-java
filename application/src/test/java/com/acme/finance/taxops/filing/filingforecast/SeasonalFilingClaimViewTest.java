package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalFilingClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalFilingClaim item = SeasonalFilingClaims.newSeasonalFilingClaim("code-879", "name-707");
        SeasonalFilingClaimView view = SeasonalFilingClaimViews.toSeasonalFilingClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalFilingClaimViews.toSeasonalFilingClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
