package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedAmortizationSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedAmortizationSummary item = CappedAmortizationSummaries.newCappedAmortizationSummary("code-959", "title-55");
        CappedAmortizationSummaryView view = CappedAmortizationSummaryViews.toCappedAmortizationSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedAmortizationSummaryViews.toCappedAmortizationSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
