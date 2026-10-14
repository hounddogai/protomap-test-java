package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DriverRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DriverRecord item = DriverRecords.newDriverRecord("code-969", "name-559");
        DriverRecordView view = DriverRecordViews.toDriverRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DriverRecordViews.toDriverRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
