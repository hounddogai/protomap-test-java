package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationVariance item = ConsolidationVariances.newConsolidationVariance("code-286", "label-368");
        ConsolidationVarianceView view = ConsolidationVarianceViews.toConsolidationVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationVarianceViews.toConsolidationVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
