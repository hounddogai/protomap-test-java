package com.acme.finance.fpna.driver.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DriverPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DriverPlan item = DriverPlans.newDriverPlan("code-234", "title-768");
        DriverPlanView view = DriverPlanViews.toDriverPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DriverPlanViews.toDriverPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
