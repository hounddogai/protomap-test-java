package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledReconciliationAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledReconciliationAudit item = ScheduledReconciliationAudits.newScheduledReconciliationAudit("code-671", "name-149");
        ScheduledReconciliationAuditView view = ScheduledReconciliationAuditViews.toScheduledReconciliationAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledReconciliationAuditViews.toScheduledReconciliationAuditViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
