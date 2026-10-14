package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualTarget item = AccrualTargets.newAccrualTarget("code-886", "title-300");
        AccrualTargetView view = AccrualTargetViews.toAccrualTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualTargetViews.toAccrualTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
