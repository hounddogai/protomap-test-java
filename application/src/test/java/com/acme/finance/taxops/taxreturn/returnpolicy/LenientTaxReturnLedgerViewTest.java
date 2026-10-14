package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientTaxReturnLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientTaxReturnLedger item = LenientTaxReturnLedgers.newLenientTaxReturnLedger("code-103", "name-187");
        LenientTaxReturnLedgerView view = LenientTaxReturnLedgerViews.toLenientTaxReturnLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientTaxReturnLedgerViews.toLenientTaxReturnLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
