package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DriverAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DriverAdjustment item = DriverAdjustments.newDriverAdjustment("code-82", "title-128");
        DriverAdjustmentView view = DriverAdjustmentViews.toDriverAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DriverAdjustmentViews.toDriverAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
