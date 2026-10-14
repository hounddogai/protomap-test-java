package com.acme.finance.closeops.elimination.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientEliminationAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientEliminationAudit item = LenientEliminationAudits.newLenientEliminationAudit("code-551", "name-977");
        LenientEliminationAuditView view = LenientEliminationAuditViews.toLenientEliminationAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientEliminationAuditViews.toLenientEliminationAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
