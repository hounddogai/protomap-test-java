package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledFilingLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledFilingLedger item = ScheduledFilingLedgers.newScheduledFilingLedger("code-97", "title-726");
        ScheduledFilingLedgerView view = ScheduledFilingLedgerViews.toScheduledFilingLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledFilingLedgerViews.toScheduledFilingLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
