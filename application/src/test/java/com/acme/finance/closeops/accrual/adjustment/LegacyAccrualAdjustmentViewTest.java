package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyAccrualAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyAccrualAdjustment item = LegacyAccrualAdjustments.newLegacyAccrualAdjustment("code-879", "title-157");
        LegacyAccrualAdjustmentView view = LegacyAccrualAdjustmentViews.toLegacyAccrualAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyAccrualAdjustmentViews.toLegacyAccrualAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
