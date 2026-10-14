package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredAmortizationAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredAmortizationAudit item = TieredAmortizationAudits.newTieredAmortizationAudit("code-876", "title-505");
        TieredAmortizationAuditView view = TieredAmortizationAuditViews.toTieredAmortizationAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredAmortizationAuditViews.toTieredAmortizationAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
