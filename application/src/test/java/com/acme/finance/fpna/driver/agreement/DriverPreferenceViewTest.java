package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DriverPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DriverPreference item = DriverPreferences.newDriverPreference("code-244", "label-348");
        DriverPreferenceView view = DriverPreferenceViews.toDriverPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DriverPreferenceViews.toDriverPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
