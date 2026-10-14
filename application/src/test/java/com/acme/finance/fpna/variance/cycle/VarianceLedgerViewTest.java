package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VarianceLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VarianceLedger item = VarianceLedgers.newVarianceLedger("code-715", "title-66");
        VarianceLedgerView view = VarianceLedgerViews.toVarianceLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VarianceLedgerViews.toVarianceLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
