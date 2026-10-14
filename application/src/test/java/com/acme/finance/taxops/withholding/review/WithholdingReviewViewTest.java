package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingReview item = WithholdingReviews.newWithholdingReview("code-368", "label-130");
        WithholdingReviewView view = WithholdingReviewViews.toWithholdingReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingReviewViews.toWithholdingReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
