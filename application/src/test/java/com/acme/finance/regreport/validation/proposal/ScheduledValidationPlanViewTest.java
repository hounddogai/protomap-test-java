package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledValidationPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledValidationPlan item = ScheduledValidationPlans.newScheduledValidationPlan("code-500", "name-389");
        ScheduledValidationPlanView view = ScheduledValidationPlanViews.toScheduledValidationPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledValidationPlanViews.toScheduledValidationPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
