package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledLiquidityProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledLiquidityProfile item = ScheduledLiquidityProfiles.newScheduledLiquidityProfile("code-586", "name-954");
        ScheduledLiquidityProfileView view = ScheduledLiquidityProfileViews.toScheduledLiquidityProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledLiquidityProfileViews.toScheduledLiquidityProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
