package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnAdjustment item = TaxReturnAdjustments.newTaxReturnAdjustment("code-789", "name-617");
        TaxReturnAdjustmentView view = TaxReturnAdjustmentViews.toTaxReturnAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnAdjustmentViews.toTaxReturnAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
