package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledTaxLotAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledTaxLotAudit item = ScheduledTaxLotAudits.newScheduledTaxLotAudit("code-100", "title-884");
        ScheduledTaxLotAuditView view = ScheduledTaxLotAuditViews.toScheduledTaxLotAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledTaxLotAuditViews.toScheduledTaxLotAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
