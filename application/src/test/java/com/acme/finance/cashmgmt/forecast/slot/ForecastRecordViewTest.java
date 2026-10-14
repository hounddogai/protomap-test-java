package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastRecord item = ForecastRecords.newForecastRecord("code-640", "title-273");
        ForecastRecordView view = ForecastRecordViews.toForecastRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastRecordViews.toForecastRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
