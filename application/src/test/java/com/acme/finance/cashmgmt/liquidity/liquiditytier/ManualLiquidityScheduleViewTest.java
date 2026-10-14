package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualLiquidityScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualLiquiditySchedule item = ManualLiquiditySchedules.newManualLiquiditySchedule("code-415", "title-971");
        ManualLiquidityScheduleView view = ManualLiquidityScheduleViews.toManualLiquidityScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualLiquidityScheduleViews.toManualLiquidityScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
