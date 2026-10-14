package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredDriverWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredDriverWindow item = TieredDriverWindows.newTieredDriverWindow("code-810", "name-157");
        TieredDriverWindowView view = TieredDriverWindowViews.toTieredDriverWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredDriverWindowViews.toTieredDriverWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
