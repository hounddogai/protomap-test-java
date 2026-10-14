package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceSegment item = StandalonePriceSegments.newStandalonePriceSegment("code-630", "name-444");
        StandalonePriceSegmentView view = StandalonePriceSegmentViews.toStandalonePriceSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceSegmentViews.toStandalonePriceSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
