package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedCapitalCallReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedCapitalCallReview item = BatchedCapitalCallReviews.newBatchedCapitalCallReview("code-191", "title-327");
        BatchedCapitalCallReviewView view = BatchedCapitalCallReviewViews.toBatchedCapitalCallReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedCapitalCallReviewViews.toBatchedCapitalCallReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
