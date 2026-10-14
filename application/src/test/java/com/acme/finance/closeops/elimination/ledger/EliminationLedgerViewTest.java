package com.acme.finance.closeops.elimination.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationLedger item = EliminationLedgers.newEliminationLedger("code-718", "title-126");
        EliminationLedgerView view = EliminationLedgerViews.toEliminationLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationLedgerViews.toEliminationLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
