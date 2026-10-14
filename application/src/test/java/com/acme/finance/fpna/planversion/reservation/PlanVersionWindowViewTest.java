package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionWindow item = PlanVersionWindows.newPlanVersionWindow("code-172", "name-583");
        PlanVersionWindowView view = PlanVersionWindowViews.toPlanVersionWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionWindowViews.toPlanVersionWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
