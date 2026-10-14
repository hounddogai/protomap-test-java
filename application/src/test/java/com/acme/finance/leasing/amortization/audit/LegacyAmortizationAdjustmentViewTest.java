package com.acme.finance.leasing.amortization.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyAmortizationAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyAmortizationAdjustment item = LegacyAmortizationAdjustments.newLegacyAmortizationAdjustment("code-113", "label-478");
        LegacyAmortizationAdjustmentView view = LegacyAmortizationAdjustmentViews.toLegacyAmortizationAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyAmortizationAdjustmentViews.toLegacyAmortizationAdjustmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
