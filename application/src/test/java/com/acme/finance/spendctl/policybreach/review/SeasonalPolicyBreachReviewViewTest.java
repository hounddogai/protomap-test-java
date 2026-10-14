package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalPolicyBreachReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalPolicyBreachReview item = SeasonalPolicyBreachReviews.newSeasonalPolicyBreachReview("code-104", "title-419");
        SeasonalPolicyBreachReviewView view = SeasonalPolicyBreachReviewViews.toSeasonalPolicyBreachReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalPolicyBreachReviewViews.toSeasonalPolicyBreachReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
