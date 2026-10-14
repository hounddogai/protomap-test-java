package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingAdjustment item = RatingAdjustments.newRatingAdjustment("code-695", "name-850");
        RatingAdjustmentView view = RatingAdjustmentViews.toRatingAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingAdjustmentViews.toRatingAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
