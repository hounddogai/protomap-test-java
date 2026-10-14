package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyPerformanceObligationSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyPerformanceObligationSegment item = LegacyPerformanceObligationSegments.newLegacyPerformanceObligationSegment("code-762", "title-268");
        LegacyPerformanceObligationSegmentView view = LegacyPerformanceObligationSegmentViews.toLegacyPerformanceObligationSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyPerformanceObligationSegmentViews.toLegacyPerformanceObligationSegmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
