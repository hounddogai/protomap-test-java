package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionLedger item = CashPositionLedgers.newCashPositionLedger("code-72", "title-865");
        CashPositionLedgerView view = CashPositionLedgerViews.toCashPositionLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionLedgerViews.toCashPositionLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
