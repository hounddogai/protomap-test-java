package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceLedger item = StandalonePriceLedgers.newStandalonePriceLedger("code-7", "name-409");
        StandalonePriceLedgerView view = StandalonePriceLedgerViews.toStandalonePriceLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceLedgerViews.toStandalonePriceLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
