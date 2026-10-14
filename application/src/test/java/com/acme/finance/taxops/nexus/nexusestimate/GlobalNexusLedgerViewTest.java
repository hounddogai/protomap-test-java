package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalNexusLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalNexusLedger item = GlobalNexusLedgers.newGlobalNexusLedger("code-312", "title-185");
        GlobalNexusLedgerView view = GlobalNexusLedgerViews.toGlobalNexusLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalNexusLedgerViews.toGlobalNexusLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
