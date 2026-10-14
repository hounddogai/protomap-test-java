package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PerformanceObligationExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PerformanceObligationException item = PerformanceObligationExceptions.newPerformanceObligationException("code-888", "label-716");
        PerformanceObligationExceptionView view = PerformanceObligationExceptionViews.toPerformanceObligationExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PerformanceObligationExceptionViews.toPerformanceObligationExceptionViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
