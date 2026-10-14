package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedBillingSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedBillingSegment item = WeightedBillingSegments.newWeightedBillingSegment("code-98", "label-501");
        WeightedBillingSegmentView view = WeightedBillingSegmentViews.toWeightedBillingSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedBillingSegmentViews.toWeightedBillingSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
