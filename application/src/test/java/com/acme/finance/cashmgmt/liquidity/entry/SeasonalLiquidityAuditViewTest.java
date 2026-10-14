package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalLiquidityAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalLiquidityAudit item = SeasonalLiquidityAudits.newSeasonalLiquidityAudit("code-788", "name-912");
        SeasonalLiquidityAuditView view = SeasonalLiquidityAuditViews.toSeasonalLiquidityAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalLiquidityAuditViews.toSeasonalLiquidityAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
