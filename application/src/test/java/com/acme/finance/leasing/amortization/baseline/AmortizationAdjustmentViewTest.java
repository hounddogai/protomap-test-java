package com.acme.finance.leasing.amortization.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AmortizationAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AmortizationAdjustment item = AmortizationAdjustments.newAmortizationAdjustment("code-963", "label-345");
        AmortizationAdjustmentView view = AmortizationAdjustmentViews.toAmortizationAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AmortizationAdjustmentViews.toAmortizationAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
