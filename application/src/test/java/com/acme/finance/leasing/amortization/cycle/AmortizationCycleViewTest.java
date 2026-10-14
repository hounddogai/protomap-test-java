package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AmortizationCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AmortizationCycle item = AmortizationCycles.newAmortizationCycle("code-390", "name-916");
        AmortizationCycleView view = AmortizationCycleViews.toAmortizationCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AmortizationCycleViews.toAmortizationCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
