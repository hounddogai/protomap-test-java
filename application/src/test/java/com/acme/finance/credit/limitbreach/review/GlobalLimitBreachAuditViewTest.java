package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalLimitBreachAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalLimitBreachAudit item = GlobalLimitBreachAudits.newGlobalLimitBreachAudit("code-278", "name-725");
        GlobalLimitBreachAuditView view = GlobalLimitBreachAuditViews.toGlobalLimitBreachAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalLimitBreachAuditViews.toGlobalLimitBreachAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
