package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionGroup item = PlanVersionGroups.newPlanVersionGroup("code-933", "label-536");
        PlanVersionGroupView view = PlanVersionGroupViews.toPlanVersionGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionGroupViews.toPlanVersionGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
