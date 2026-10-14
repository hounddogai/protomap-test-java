package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledDistributionAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledDistributionAudit item = ScheduledDistributionAudits.newScheduledDistributionAudit("code-360", "label-995");
        ScheduledDistributionAuditView view = ScheduledDistributionAuditViews.toScheduledDistributionAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledDistributionAuditViews.toScheduledDistributionAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
