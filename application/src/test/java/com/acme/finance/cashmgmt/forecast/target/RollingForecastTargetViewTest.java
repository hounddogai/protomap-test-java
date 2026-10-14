package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingForecastTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingForecastTarget item = RollingForecastTargets.newRollingForecastTarget("code-553", "label-177");
        RollingForecastTargetView view = RollingForecastTargetViews.toRollingForecastTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingForecastTargetViews.toRollingForecastTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
