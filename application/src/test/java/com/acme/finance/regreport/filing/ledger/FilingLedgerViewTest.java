package com.acme.finance.regreport.filing.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingLedger item = FilingLedgers.newFilingLedger("code-705", "title-858");
        FilingLedgerView view = FilingLedgerViews.toFilingLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingLedgerViews.toFilingLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
