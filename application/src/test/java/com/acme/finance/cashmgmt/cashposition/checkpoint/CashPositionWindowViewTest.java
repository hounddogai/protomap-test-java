package com.acme.finance.cashmgmt.cashposition.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionWindow item = CashPositionWindows.newCashPositionWindow("code-65", "name-883");
        CashPositionWindowView view = CashPositionWindowViews.toCashPositionWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionWindowViews.toCashPositionWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
