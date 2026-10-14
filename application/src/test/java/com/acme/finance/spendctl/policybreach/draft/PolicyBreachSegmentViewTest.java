package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachSegment item = PolicyBreachSegments.newPolicyBreachSegment("code-632", "label-211");
        PolicyBreachSegmentView view = PolicyBreachSegmentViews.toPolicyBreachSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachSegmentViews.toPolicyBreachSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
