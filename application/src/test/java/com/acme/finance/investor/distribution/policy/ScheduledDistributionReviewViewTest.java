package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledDistributionReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledDistributionReview item = ScheduledDistributionReviews.newScheduledDistributionReview("code-230", "name-342");
        ScheduledDistributionReviewView view = ScheduledDistributionReviewViews.toScheduledDistributionReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledDistributionReviewViews.toScheduledDistributionReviewViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
