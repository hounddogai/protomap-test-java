package com.acme.finance.taxops.taxlot.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotMapping item = TaxLotMappings.newTaxLotMapping("code-985", "label-952");
        TaxLotMappingView view = TaxLotMappingViews.toTaxLotMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotMappingViews.toTaxLotMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
