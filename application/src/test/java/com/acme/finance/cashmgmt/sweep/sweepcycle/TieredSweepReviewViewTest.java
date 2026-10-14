package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredSweepReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredSweepReview item = TieredSweepReviews.newTieredSweepReview("code-866", "name-645");
        TieredSweepReviewView view = TieredSweepReviewViews.toTieredSweepReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredSweepReviewViews.toTieredSweepReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
