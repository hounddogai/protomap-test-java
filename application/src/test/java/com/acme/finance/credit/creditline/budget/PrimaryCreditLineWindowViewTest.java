package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryCreditLineWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryCreditLineWindow item = PrimaryCreditLineWindows.newPrimaryCreditLineWindow("code-177", "name-417");
        PrimaryCreditLineWindowView view = PrimaryCreditLineWindowViews.toPrimaryCreditLineWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryCreditLineWindowViews.toPrimaryCreditLineWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
