package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioBudget item = ScenarioBudgets.newScenarioBudget("code-570", "label-840");
        ScenarioBudgetView view = ScenarioBudgetViews.toScenarioBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioBudgetViews.toScenarioBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
