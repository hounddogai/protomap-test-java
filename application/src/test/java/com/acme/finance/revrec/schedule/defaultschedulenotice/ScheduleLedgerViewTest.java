package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleLedger item = ScheduleLedgers.newScheduleLedger("code-918", "label-312");
        ScheduleLedgerView view = ScheduleLedgerViews.toScheduleLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleLedgerViews.toScheduleLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
