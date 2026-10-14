package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyTaxReturnReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyTaxReturnReview item = LegacyTaxReturnReviews.newLegacyTaxReturnReview("code-137", "label-257");
        LegacyTaxReturnReviewView view = LegacyTaxReturnReviewViews.toLegacyTaxReturnReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyTaxReturnReviewViews.toLegacyTaxReturnReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
