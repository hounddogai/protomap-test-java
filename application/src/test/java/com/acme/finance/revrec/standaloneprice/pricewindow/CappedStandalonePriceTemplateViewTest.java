package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedStandalonePriceTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedStandalonePriceTemplate item = CappedStandalonePriceTemplates.newCappedStandalonePriceTemplate("code-864", "name-795");
        CappedStandalonePriceTemplateView view = CappedStandalonePriceTemplateViews.toCappedStandalonePriceTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedStandalonePriceTemplateViews.toCappedStandalonePriceTemplateViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
