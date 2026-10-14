package com.acme.finance.revrec.deferral.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralAudit item = DeferralAudits.newDeferralAudit("code-556", "title-311");
        DeferralAuditView view = DeferralAuditViews.toDeferralAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralAuditViews.toDeferralAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
