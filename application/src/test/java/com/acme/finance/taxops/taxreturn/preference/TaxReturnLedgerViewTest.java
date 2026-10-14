package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnLedger item = TaxReturnLedgers.newTaxReturnLedger("code-521", "title-697");
        TaxReturnLedgerView view = TaxReturnLedgerViews.toTaxReturnLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnLedgerViews.toTaxReturnLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
