package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackPerformanceObligationException item = FallbackPerformanceObligationExceptions.newFallbackPerformanceObligationException(
                "code-953",
                "name-875");
        FallbackPerformanceObligationExceptionView view = FallbackPerformanceObligationExceptionViews.toFallbackPerformanceObligationExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackPerformanceObligationExceptionViews.toFallbackPerformanceObligationExceptionViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
