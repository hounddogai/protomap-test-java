package com.acme.finance.credit.collateral.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CollateralPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CollateralPlan item = CollateralPlans.newCollateralPlan("code-658", "title-384");
        CollateralPlanView view = CollateralPlanViews.toCollateralPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CollateralPlanViews.toCollateralPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
