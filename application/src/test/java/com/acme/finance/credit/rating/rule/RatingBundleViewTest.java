package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingBundle item = RatingBundles.newRatingBundle("code-75", "name-39");
        RatingBundleView view = RatingBundleViews.toRatingBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingBundleViews.toRatingBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
