package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultTaxLotMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultTaxLotMapping item = DefaultTaxLotMappings.newDefaultTaxLotMapping("code-953", "name-568");
        DefaultTaxLotMappingView view = DefaultTaxLotMappingViews.toDefaultTaxLotMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultTaxLotMappingViews.toDefaultTaxLotMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
