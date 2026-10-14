package com.acme.finance.credit.rating.seasonalratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryRatingOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryRatingOverride item = PrimaryRatingOverrides.newPrimaryRatingOverride("code-704", "name-728");
        PrimaryRatingOverrideView view = PrimaryRatingOverrideViews.toPrimaryRatingOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryRatingOverrideViews.toPrimaryRatingOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
