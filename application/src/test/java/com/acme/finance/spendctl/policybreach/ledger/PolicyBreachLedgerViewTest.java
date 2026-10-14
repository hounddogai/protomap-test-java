package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachLedger item = PolicyBreachLedgers.newPolicyBreachLedger("code-453", "name-830");
        PolicyBreachLedgerView view = PolicyBreachLedgerViews.toPolicyBreachLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachLedgerViews.toPolicyBreachLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
