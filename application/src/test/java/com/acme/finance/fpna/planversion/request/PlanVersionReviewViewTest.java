package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionReview item = PlanVersionReviews.newPlanVersionReview("code-352", "title-253");
        PlanVersionReviewView view = PlanVersionReviewViews.toPlanVersionReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionReviewViews.toPlanVersionReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
