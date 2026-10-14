package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveRatingPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveRatingPlan item = AdaptiveRatingPlans.newAdaptiveRatingPlan("code-927", "title-562");
        AdaptiveRatingPlanView view = AdaptiveRatingPlanViews.toAdaptiveRatingPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveRatingPlanViews.toAdaptiveRatingPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
