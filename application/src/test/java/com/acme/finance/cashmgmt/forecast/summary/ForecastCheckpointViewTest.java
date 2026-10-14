package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastCheckpoint item = ForecastCheckpoints.newForecastCheckpoint("code-197", "title-541");
        ForecastCheckpointView view = ForecastCheckpointViews.toForecastCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastCheckpointViews.toForecastCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
