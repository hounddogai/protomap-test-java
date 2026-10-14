package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardForecast item = PurchaseCardForecasts.newPurchaseCardForecast("code-153", "title-384");
        PurchaseCardForecastView view = PurchaseCardForecastViews.toPurchaseCardForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardForecastViews.toPurchaseCardForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
