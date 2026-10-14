package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavReview item = NavReviews.newNavReview("code-197", "name-175");
        NavReviewView view = NavReviewViews.toNavReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavReviewViews.toNavReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
