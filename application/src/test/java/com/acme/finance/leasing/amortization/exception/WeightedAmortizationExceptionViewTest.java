package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedAmortizationExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedAmortizationException item = WeightedAmortizationExceptions.newWeightedAmortizationException("code-126", "name-164");
        WeightedAmortizationExceptionView view = WeightedAmortizationExceptionViews.toWeightedAmortizationExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedAmortizationExceptionViews.toWeightedAmortizationExceptionViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
