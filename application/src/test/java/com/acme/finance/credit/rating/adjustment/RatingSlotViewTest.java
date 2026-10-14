package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingSlot item = RatingSlots.newRatingSlot("code-590", "name-968");
        RatingSlotView view = RatingSlotViews.toRatingSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingSlotViews.toRatingSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
