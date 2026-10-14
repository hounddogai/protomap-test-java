package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementPlan item = RemeasurementPlans.newRemeasurementPlan("code-471", "title-205");
        RemeasurementPlanView view = RemeasurementPlanViews.toRemeasurementPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementPlanViews.toRemeasurementPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
