package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualAudit item = AccrualAudits.newAccrualAudit("code-52", "name-584");
        AccrualAuditView view = AccrualAuditViews.toAccrualAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualAuditViews.toAccrualAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
