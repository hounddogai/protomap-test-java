package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionRollup item = CashPositionRollups.newCashPositionRollup("code-283", "name-467");
        CashPositionRollupView view = CashPositionRollupViews.toCashPositionRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionRollupViews.toCashPositionRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
