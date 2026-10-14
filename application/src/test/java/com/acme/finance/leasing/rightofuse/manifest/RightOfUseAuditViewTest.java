package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseAudit item = RightOfUseAudits.newRightOfUseAudit("code-861", "name-691");
        RightOfUseAuditView view = RightOfUseAuditViews.toRightOfUseAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseAuditViews.toRightOfUseAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
