package com.acme.finance.taxops.nexus.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackNexusSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackNexusSegment item = FallbackNexusSegments.newFallbackNexusSegment("code-899", "name-970");
        FallbackNexusSegmentView view = FallbackNexusSegmentViews.toFallbackNexusSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackNexusSegmentViews.toFallbackNexusSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
