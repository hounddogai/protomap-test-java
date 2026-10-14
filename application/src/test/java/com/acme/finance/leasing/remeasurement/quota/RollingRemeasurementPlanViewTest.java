package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingRemeasurementPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingRemeasurementPlan item = RollingRemeasurementPlans.newRollingRemeasurementPlan("code-348", "title-852");
        RollingRemeasurementPlanView view = RollingRemeasurementPlanViews.toRollingRemeasurementPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingRemeasurementPlanViews.toRollingRemeasurementPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
