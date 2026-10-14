package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedPerformanceObligationExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedPerformanceObligationException item = BatchedPerformanceObligationExceptions.newBatchedPerformanceObligationException("code-724", "name-84");
        BatchedPerformanceObligationExceptionView view = BatchedPerformanceObligationExceptionViews.toBatchedPerformanceObligationExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedPerformanceObligationExceptionViews.toBatchedPerformanceObligationExceptionViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
