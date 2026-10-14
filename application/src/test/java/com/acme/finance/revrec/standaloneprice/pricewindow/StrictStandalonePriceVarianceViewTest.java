package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictStandalonePriceVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictStandalonePriceVariance item = StrictStandalonePriceVariances.newStrictStandalonePriceVariance("code-981", "name-309");
        StrictStandalonePriceVarianceView view = StrictStandalonePriceVarianceViews.toStrictStandalonePriceVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictStandalonePriceVarianceViews.toStrictStandalonePriceVarianceViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
