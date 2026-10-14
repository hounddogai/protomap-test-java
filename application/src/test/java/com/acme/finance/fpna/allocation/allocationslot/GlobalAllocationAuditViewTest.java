package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalAllocationAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalAllocationAudit item = GlobalAllocationAudits.newGlobalAllocationAudit("code-636", "title-689");
        GlobalAllocationAuditView view = GlobalAllocationAuditViews.toGlobalAllocationAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalAllocationAuditViews.toGlobalAllocationAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
