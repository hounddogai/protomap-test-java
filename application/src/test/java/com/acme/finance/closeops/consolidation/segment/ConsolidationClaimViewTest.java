package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationClaim item = ConsolidationClaims.newConsolidationClaim("code-357", "title-684");
        ConsolidationClaimView view = ConsolidationClaimViews.toConsolidationClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationClaimViews.toConsolidationClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
