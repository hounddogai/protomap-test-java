package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualReview item = AccrualReviews.newAccrualReview("code-304", "title-3");
        AccrualReviewView view = AccrualReviewViews.toAccrualReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualReviewViews.toAccrualReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
