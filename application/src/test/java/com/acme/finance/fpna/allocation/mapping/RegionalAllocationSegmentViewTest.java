package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalAllocationSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalAllocationSegment item = RegionalAllocationSegments.newRegionalAllocationSegment("code-49", "title-706");
        RegionalAllocationSegmentView view = RegionalAllocationSegmentViews.toRegionalAllocationSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalAllocationSegmentViews.toRegionalAllocationSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
