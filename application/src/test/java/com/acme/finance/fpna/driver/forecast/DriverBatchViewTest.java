package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DriverBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DriverBatch item = DriverBatches.newDriverBatch("code-580", "title-645");
        DriverBatchView view = DriverBatchViews.toDriverBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DriverBatchViews.toDriverBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
