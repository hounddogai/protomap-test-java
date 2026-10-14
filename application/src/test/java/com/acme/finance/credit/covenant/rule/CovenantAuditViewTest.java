package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantAudit item = CovenantAudits.newCovenantAudit("code-262", "name-787");
        CovenantAuditView view = CovenantAuditViews.toCovenantAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantAuditViews.toCovenantAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
