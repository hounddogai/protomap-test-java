package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingPlan item = FilingPlans.newFilingPlan("code-135", "label-969");
        FilingPlanView view = FilingPlanViews.toFilingPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingPlanViews.toFilingPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
