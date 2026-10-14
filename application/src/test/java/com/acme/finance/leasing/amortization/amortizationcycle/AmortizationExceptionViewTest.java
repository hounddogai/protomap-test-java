package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AmortizationExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AmortizationException item = AmortizationExceptions.newAmortizationException("code-540", "label-763");
        AmortizationExceptionView view = AmortizationExceptionViews.toAmortizationExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AmortizationExceptionViews.toAmortizationExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
