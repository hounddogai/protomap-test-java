package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DriverMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DriverMapping item = DriverMappings.newDriverMapping("code-871", "title-489");
        DriverMappingView view = DriverMappingViews.toDriverMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DriverMappingViews.toDriverMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
