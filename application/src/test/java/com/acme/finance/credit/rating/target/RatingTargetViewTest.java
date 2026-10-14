package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingTarget item = RatingTargets.newRatingTarget("code-200", "label-991");
        RatingTargetView view = RatingTargetViews.toRatingTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingTargetViews.toRatingTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
