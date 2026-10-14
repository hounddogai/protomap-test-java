package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalCapitalCallLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalCapitalCallLedger item = RegionalCapitalCallLedgers.newRegionalCapitalCallLedger("code-675", "title-582");
        RegionalCapitalCallLedgerView view = RegionalCapitalCallLedgerViews.toRegionalCapitalCallLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalCapitalCallLedgerViews.toRegionalCapitalCallLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
