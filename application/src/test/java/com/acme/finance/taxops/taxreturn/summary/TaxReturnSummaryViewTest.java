package com.acme.finance.taxops.taxreturn.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnSummary item = TaxReturnSummaries.newTaxReturnSummary("code-991", "label-220");
        TaxReturnSummaryView view = TaxReturnSummaryViews.toTaxReturnSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnSummaryViews.toTaxReturnSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
