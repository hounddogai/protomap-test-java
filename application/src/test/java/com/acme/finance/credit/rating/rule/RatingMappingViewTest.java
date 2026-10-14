package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingMapping item = RatingMappings.newRatingMapping("code-225", "title-122");
        RatingMappingView view = RatingMappingViews.toRatingMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingMappingViews.toRatingMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
