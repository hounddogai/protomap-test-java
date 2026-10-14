package com.acme.finance.spendctl.vendorspend.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VendorSpendAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VendorSpendAudit item = VendorSpendAudits.newVendorSpendAudit("code-592", "name-163");
        VendorSpendAuditView view = VendorSpendAuditViews.toVendorSpendAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VendorSpendAuditViews.toVendorSpendAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
