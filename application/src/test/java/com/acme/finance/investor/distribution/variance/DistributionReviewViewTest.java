package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionReview item = DistributionReviews.newDistributionReview("code-203", "title-412");
        DistributionReviewView view = DistributionReviewViews.toDistributionReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionReviewViews.toDistributionReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
