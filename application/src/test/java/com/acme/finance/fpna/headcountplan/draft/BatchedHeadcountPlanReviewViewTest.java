package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedHeadcountPlanReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedHeadcountPlanReview item = BatchedHeadcountPlanReviews.newBatchedHeadcountPlanReview("code-497", "title-958");
        BatchedHeadcountPlanReviewView view = BatchedHeadcountPlanReviewViews.toBatchedHeadcountPlanReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedHeadcountPlanReviewViews.toBatchedHeadcountPlanReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
