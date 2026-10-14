package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingStandalonePriceReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingStandalonePriceReview item = RollingStandalonePriceReviews.newRollingStandalonePriceReview("code-341", "name-668");
        RollingStandalonePriceReviewView view = RollingStandalonePriceReviewViews.toRollingStandalonePriceReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingStandalonePriceReviewViews.toRollingStandalonePriceReviewViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
