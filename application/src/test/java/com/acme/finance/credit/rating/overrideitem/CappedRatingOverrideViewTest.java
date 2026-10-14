package com.acme.finance.credit.rating.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedRatingOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedRatingOverride item = CappedRatingOverrides.newCappedRatingOverride("code-985", "label-298");
        CappedRatingOverrideView view = CappedRatingOverrideViews.toCappedRatingOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedRatingOverrideViews.toCappedRatingOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
