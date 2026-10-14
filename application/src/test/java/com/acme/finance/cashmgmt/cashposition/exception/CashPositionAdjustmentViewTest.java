package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionAdjustment item = CashPositionAdjustments.newCashPositionAdjustment("code-248", "label-43");
        CashPositionAdjustmentView view = CashPositionAdjustmentViews.toCashPositionAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionAdjustmentViews.toCashPositionAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
