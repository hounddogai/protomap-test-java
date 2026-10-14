package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotAudit item = TaxLotAudits.newTaxLotAudit("code-367", "name-557");
        TaxLotAuditView view = TaxLotAuditViews.toTaxLotAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotAuditViews.toTaxLotAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
