package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalLiquidityRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalLiquidityRequest item = SeasonalLiquidityRequests.newSeasonalLiquidityRequest("code-927", "title-153");
        SeasonalLiquidityRequestView view = SeasonalLiquidityRequestViews.toSeasonalLiquidityRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalLiquidityRequestViews.toSeasonalLiquidityRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
