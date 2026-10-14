package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanForecast item = HeadcountPlanForecasts.newHeadcountPlanForecast("code-849", "name-760");
        HeadcountPlanForecastView view = HeadcountPlanForecastViews.toHeadcountPlanForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanForecastViews.toHeadcountPlanForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
