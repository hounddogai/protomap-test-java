package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnVariance item = TaxReturnVariances.newTaxReturnVariance("code-311", "title-896");
        TaxReturnVarianceView view = TaxReturnVarianceViews.toTaxReturnVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnVarianceViews.toTaxReturnVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
