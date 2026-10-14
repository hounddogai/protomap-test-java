package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientAmortizationSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientAmortizationSummary item = LenientAmortizationSummaries.newLenientAmortizationSummary("code-215", "title-740");
        LenientAmortizationSummaryView view = LenientAmortizationSummaryViews.toLenientAmortizationSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientAmortizationSummaryViews.toLenientAmortizationSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
