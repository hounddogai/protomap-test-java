package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedAccrualLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedAccrualLedger item = CappedAccrualLedgers.newCappedAccrualLedger("code-61", "label-138");
        CappedAccrualLedgerView view = CappedAccrualLedgerViews.toCappedAccrualLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedAccrualLedgerViews.toCappedAccrualLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
