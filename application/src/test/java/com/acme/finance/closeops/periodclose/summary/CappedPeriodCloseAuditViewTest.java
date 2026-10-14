package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedPeriodCloseAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedPeriodCloseAudit item = CappedPeriodCloseAudits.newCappedPeriodCloseAudit("code-770", "name-283");
        CappedPeriodCloseAuditView view = CappedPeriodCloseAuditViews.toCappedPeriodCloseAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedPeriodCloseAuditViews.toCappedPeriodCloseAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
