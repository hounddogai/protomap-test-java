package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictStatutoryReturnLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictStatutoryReturnLedger item = StrictStatutoryReturnLedgers.newStrictStatutoryReturnLedger("code-908", "title-957");
        StrictStatutoryReturnLedgerView view = StrictStatutoryReturnLedgerViews.toStrictStatutoryReturnLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictStatutoryReturnLedgerViews.toStrictStatutoryReturnLedgerViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
