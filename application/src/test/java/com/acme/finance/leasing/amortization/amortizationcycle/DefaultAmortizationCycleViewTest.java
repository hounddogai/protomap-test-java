package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultAmortizationCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultAmortizationCycle item = DefaultAmortizationCycles.newDefaultAmortizationCycle("code-81", "name-620");
        DefaultAmortizationCycleView view = DefaultAmortizationCycleViews.toDefaultAmortizationCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultAmortizationCycleViews.toDefaultAmortizationCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
