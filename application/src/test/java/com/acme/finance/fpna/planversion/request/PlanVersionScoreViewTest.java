package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionScore item = PlanVersionScores.newPlanVersionScore("code-333", "label-617");
        PlanVersionScoreView view = PlanVersionScoreViews.toPlanVersionScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionScoreViews.toPlanVersionScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
