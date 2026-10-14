package com.acme.finance.taxops.withholding.withholdingreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredWithholdingReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredWithholdingReview item = TieredWithholdingReviews.newTieredWithholdingReview("code-850", "name-645");
        TieredWithholdingReviewView view = TieredWithholdingReviewViews.toTieredWithholdingReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredWithholdingReviewViews.toTieredWithholdingReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
