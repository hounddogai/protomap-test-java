package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LimitBreachLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LimitBreachLedger item = LimitBreachLedgers.newLimitBreachLedger("code-640", "label-563");
        LimitBreachLedgerView view = LimitBreachLedgerViews.toLimitBreachLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LimitBreachLedgerViews.toLimitBreachLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
