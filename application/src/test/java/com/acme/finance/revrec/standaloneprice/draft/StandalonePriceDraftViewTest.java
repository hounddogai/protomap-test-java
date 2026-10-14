package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceDraft item = StandalonePriceDrafts.newStandalonePriceDraft("code-655", "title-529");
        StandalonePriceDraftView view = StandalonePriceDraftViews.toStandalonePriceDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceDraftViews.toStandalonePriceDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
