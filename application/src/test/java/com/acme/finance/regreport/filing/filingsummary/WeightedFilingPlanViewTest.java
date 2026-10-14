package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedFilingPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedFilingPlan item = WeightedFilingPlans.newWeightedFilingPlan("code-933", "title-550");
        WeightedFilingPlanView view = WeightedFilingPlanViews.toWeightedFilingPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedFilingPlanViews.toWeightedFilingPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
