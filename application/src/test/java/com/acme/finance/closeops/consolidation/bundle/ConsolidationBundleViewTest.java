package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationBundle item = ConsolidationBundles.newConsolidationBundle("code-842", "title-163");
        ConsolidationBundleView view = ConsolidationBundleViews.toConsolidationBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationBundleViews.toConsolidationBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
