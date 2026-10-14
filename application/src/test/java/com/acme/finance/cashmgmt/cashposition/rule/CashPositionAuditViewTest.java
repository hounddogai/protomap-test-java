package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionAudit item = CashPositionAudits.newCashPositionAudit("code-570", "name-662");
        CashPositionAuditView view = CashPositionAuditViews.toCashPositionAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionAuditViews.toCashPositionAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
