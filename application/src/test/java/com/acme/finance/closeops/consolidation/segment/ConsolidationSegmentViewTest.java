package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationSegment item = ConsolidationSegments.newConsolidationSegment("code-400", "name-27");
        ConsolidationSegmentView view = ConsolidationSegmentViews.toConsolidationSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationSegmentViews.toConsolidationSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
