package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryRatingPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryRatingPlan item = PrimaryRatingPlans.newPrimaryRatingPlan("code-103", "label-477");
        PrimaryRatingPlanView view = PrimaryRatingPlanViews.toPrimaryRatingPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryRatingPlanViews.toPrimaryRatingPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
