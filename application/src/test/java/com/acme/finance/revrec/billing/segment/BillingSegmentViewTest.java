package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingSegment item = BillingSegments.newBillingSegment("code-195", "name-52");
        BillingSegmentView view = BillingSegmentViews.toBillingSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingSegmentViews.toBillingSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
