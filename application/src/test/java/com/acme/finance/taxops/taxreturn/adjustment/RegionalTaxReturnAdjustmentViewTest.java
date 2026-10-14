package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalTaxReturnAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalTaxReturnAdjustment item = RegionalTaxReturnAdjustments.newRegionalTaxReturnAdjustment("code-474", "title-764");
        RegionalTaxReturnAdjustmentView view = RegionalTaxReturnAdjustmentViews.toRegionalTaxReturnAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalTaxReturnAdjustmentViews.toRegionalTaxReturnAdjustmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
