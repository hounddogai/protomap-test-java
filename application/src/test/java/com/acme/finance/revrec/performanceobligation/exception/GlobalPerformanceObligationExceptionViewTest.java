package com.acme.finance.revrec.performanceobligation.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalPerformanceObligationException item = GlobalPerformanceObligationExceptions.newGlobalPerformanceObligationException("code-370", "name-131");
        GlobalPerformanceObligationExceptionView view = GlobalPerformanceObligationExceptionViews.toGlobalPerformanceObligationExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalPerformanceObligationExceptionViews.toGlobalPerformanceObligationExceptionViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
