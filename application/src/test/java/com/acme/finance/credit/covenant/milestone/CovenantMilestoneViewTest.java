package com.acme.finance.credit.covenant.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantMilestone item = CovenantMilestones.newCovenantMilestone("code-443", "label-841");
        CovenantMilestoneView view = CovenantMilestoneViews.toCovenantMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantMilestoneViews.toCovenantMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
