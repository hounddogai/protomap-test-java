package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingRenewalReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingRenewalReview item = PendingRenewalReviews.newPendingRenewalReview("code-362", "name-541");
        PendingRenewalReviewView view = PendingRenewalReviewViews.toPendingRenewalReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingRenewalReviewViews.toPendingRenewalReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
