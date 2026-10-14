package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LimitBreachReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LimitBreachReview item = LimitBreachReviews.newLimitBreachReview("code-728", "label-444");
        LimitBreachReviewView view = LimitBreachReviewViews.toLimitBreachReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LimitBreachReviewViews.toLimitBreachReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
