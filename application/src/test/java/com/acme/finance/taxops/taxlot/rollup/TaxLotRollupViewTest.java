package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotRollup item = TaxLotRollups.newTaxLotRollup("code-708", "label-238");
        TaxLotRollupView view = TaxLotRollupViews.toTaxLotRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotRollupViews.toTaxLotRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
