package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionSegment item = DistributionSegments.newDistributionSegment("code-195", "title-887");
        DistributionSegmentView view = DistributionSegmentViews.toDistributionSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionSegmentViews.toDistributionSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
