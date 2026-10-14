package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledReconciliationGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledReconciliationGroup item = ScheduledReconciliationGroups.newScheduledReconciliationGroup("code-756", "title-415");
        ScheduledReconciliationGroupView view = ScheduledReconciliationGroupViews.toScheduledReconciliationGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledReconciliationGroupViews.toScheduledReconciliationGroupViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
