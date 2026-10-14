package com.acme.finance.cashmgmt.forecast.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedForecastExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedForecastException item = BatchedForecastExceptions.newBatchedForecastException("code-784", "name-585");
        BatchedForecastExceptionView view = BatchedForecastExceptionViews.toBatchedForecastExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedForecastExceptionViews.toBatchedForecastExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
