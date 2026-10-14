package com.acme.finance.taxops.taxreturn.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnMapping item = TaxReturnMappings.newTaxReturnMapping("code-255", "label-834");
        TaxReturnMappingView view = TaxReturnMappingViews.toTaxReturnMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnMappingViews.toTaxReturnMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
