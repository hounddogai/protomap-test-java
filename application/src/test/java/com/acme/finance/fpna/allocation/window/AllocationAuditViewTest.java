package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationAudit item = AllocationAudits.newAllocationAudit("code-187", "title-980");
        AllocationAuditView view = AllocationAuditViews.toAllocationAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationAuditViews.toAllocationAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
