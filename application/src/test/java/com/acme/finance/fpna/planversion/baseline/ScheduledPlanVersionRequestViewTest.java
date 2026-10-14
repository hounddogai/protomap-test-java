package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledPlanVersionRequest item = ScheduledPlanVersionRequests.newScheduledPlanVersionRequest("code-614", "title-679");
        ScheduledPlanVersionRequestView view = ScheduledPlanVersionRequestViews.toScheduledPlanVersionRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledPlanVersionRequestViews.toScheduledPlanVersionRequestViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
