package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedForecastAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedForecastAudit item = CappedForecastAudits.newCappedForecastAudit("code-866", "name-906");
        CappedForecastAuditView view = CappedForecastAuditViews.toCappedForecastAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedForecastAuditViews.toCappedForecastAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
