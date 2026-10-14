package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualPlan item = AccrualPlans.newAccrualPlan("code-415", "name-384");
        AccrualPlanView view = AccrualPlanViews.toAccrualPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualPlanViews.toAccrualPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
