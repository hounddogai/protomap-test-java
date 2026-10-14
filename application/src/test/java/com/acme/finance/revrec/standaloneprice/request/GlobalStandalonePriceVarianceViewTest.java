package com.acme.finance.revrec.standaloneprice.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalStandalonePriceVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalStandalonePriceVariance item = GlobalStandalonePriceVariances.newGlobalStandalonePriceVariance("code-83", "label-312");
        GlobalStandalonePriceVarianceView view = GlobalStandalonePriceVarianceViews.toGlobalStandalonePriceVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalStandalonePriceVarianceViews.toGlobalStandalonePriceVarianceViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
