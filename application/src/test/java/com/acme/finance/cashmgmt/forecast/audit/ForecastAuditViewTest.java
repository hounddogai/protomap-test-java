package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastAudit item = ForecastAudits.newForecastAudit("code-629", "title-401");
        ForecastAuditView view = ForecastAuditViews.toForecastAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastAuditViews.toForecastAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
