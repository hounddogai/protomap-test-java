package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnReview item = TaxReturnReviews.newTaxReturnReview("code-635", "name-488");
        TaxReturnReviewView view = TaxReturnReviewViews.toTaxReturnReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnReviewViews.toTaxReturnReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
