package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveAmortizationAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveAmortizationAdjustment item = AdaptiveAmortizationAdjustments.newAdaptiveAmortizationAdjustment("code-922", "title-198");
        AdaptiveAmortizationAdjustmentView view = AdaptiveAmortizationAdjustmentViews.toAdaptiveAmortizationAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveAmortizationAdjustmentViews.toAdaptiveAmortizationAdjustmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
