package com.acme.finance.taxops.taxlot.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotTemplate item = TaxLotTemplates.newTaxLotTemplate("code-927", "name-453");
        TaxLotTemplateView view = TaxLotTemplateViews.toTaxLotTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotTemplateViews.toTaxLotTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
