package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingPreference item = RatingPreferences.newRatingPreference("code-728", "title-337");
        RatingPreferenceView view = RatingPreferenceViews.toRatingPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingPreferenceViews.toRatingPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
