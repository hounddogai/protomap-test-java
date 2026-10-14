package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingPolicyBreachSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingPolicyBreachSegment item = RollingPolicyBreachSegments.newRollingPolicyBreachSegment("code-117", "label-69");
        RollingPolicyBreachSegmentView view = RollingPolicyBreachSegmentViews.toRollingPolicyBreachSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingPolicyBreachSegmentViews.toRollingPolicyBreachSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
