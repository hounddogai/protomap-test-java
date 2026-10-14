package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseAudit item = PeriodCloseAudits.newPeriodCloseAudit("code-357", "name-510");
        PeriodCloseAuditView view = PeriodCloseAuditViews.toPeriodCloseAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseAuditViews.toPeriodCloseAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
