package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryStandalonePriceReview item = PrimaryStandalonePriceReviews.newPrimaryStandalonePriceReview("code-619", "label-163");
        PrimaryStandalonePriceReviewView view = PrimaryStandalonePriceReviewViews.toPrimaryStandalonePriceReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryStandalonePriceReviewViews.toPrimaryStandalonePriceReviewViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
