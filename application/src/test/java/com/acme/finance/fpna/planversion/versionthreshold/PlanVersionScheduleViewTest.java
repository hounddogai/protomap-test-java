package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionSchedule item = PlanVersionSchedules.newPlanVersionSchedule("code-440", "label-111");
        PlanVersionScheduleView view = PlanVersionScheduleViews.toPlanVersionScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionScheduleViews.toPlanVersionScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
