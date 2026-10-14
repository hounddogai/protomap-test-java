package com.acme.finance.credit.limitbreach.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LimitBreachSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LimitBreachSegment item = LimitBreachSegments.newLimitBreachSegment("code-955", "name-634");
        LimitBreachSegmentView view = LimitBreachSegmentViews.toLimitBreachSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LimitBreachSegmentViews.toLimitBreachSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
