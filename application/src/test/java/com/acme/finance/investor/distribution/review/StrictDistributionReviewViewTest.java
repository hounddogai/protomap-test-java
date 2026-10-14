package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictDistributionReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictDistributionReview item = StrictDistributionReviews.newStrictDistributionReview("code-175", "label-992");
        StrictDistributionReviewView view = StrictDistributionReviewViews.toStrictDistributionReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictDistributionReviewViews.toStrictDistributionReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
