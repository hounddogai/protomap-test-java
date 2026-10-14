package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastException item = ForecastExceptions.newForecastException("code-352", "label-225");
        ForecastExceptionView view = ForecastExceptionViews.toForecastExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastExceptionViews.toForecastExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
