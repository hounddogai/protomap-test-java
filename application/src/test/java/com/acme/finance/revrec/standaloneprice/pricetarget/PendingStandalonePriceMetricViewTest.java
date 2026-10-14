package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingStandalonePriceMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingStandalonePriceMetric item = PendingStandalonePriceMetrics.newPendingStandalonePriceMetric("code-400", "title-663");
        PendingStandalonePriceMetricView view = PendingStandalonePriceMetricViews.toPendingStandalonePriceMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingStandalonePriceMetricViews.toPendingStandalonePriceMetricViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
