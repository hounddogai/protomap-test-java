package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationPlan item = EliminationPlans.newEliminationPlan("code-985", "name-612");
        EliminationPlanView view = EliminationPlanViews.toEliminationPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationPlanViews.toEliminationPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
