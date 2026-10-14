package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledPlanVersionRollup item = ScheduledPlanVersionRollups.newScheduledPlanVersionRollup("code-483", "label-452");
        ScheduledPlanVersionRollupView view = ScheduledPlanVersionRollupViews.toScheduledPlanVersionRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledPlanVersionRollupViews.toScheduledPlanVersionRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
