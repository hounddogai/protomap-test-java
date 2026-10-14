package com.acme.finance.closeops.consolidation.consolidationprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationTier item = ConsolidationTiers.newConsolidationTier("code-769", "name-461");
        ConsolidationTierView view = ConsolidationTierViews.toConsolidationTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationTierViews.toConsolidationTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
