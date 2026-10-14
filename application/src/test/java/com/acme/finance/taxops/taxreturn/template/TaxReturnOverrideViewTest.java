package com.acme.finance.taxops.taxreturn.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnOverride item = TaxReturnOverrides.newTaxReturnOverride("code-228", "title-601");
        TaxReturnOverrideView view = TaxReturnOverrideViews.toTaxReturnOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnOverrideViews.toTaxReturnOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
