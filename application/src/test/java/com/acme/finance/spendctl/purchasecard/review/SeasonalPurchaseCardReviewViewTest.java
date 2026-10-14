package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalPurchaseCardReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalPurchaseCardReview item = SeasonalPurchaseCardReviews.newSeasonalPurchaseCardReview("code-551", "title-236");
        SeasonalPurchaseCardReviewView view = SeasonalPurchaseCardReviewViews.toSeasonalPurchaseCardReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalPurchaseCardReviewViews.toSeasonalPurchaseCardReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
