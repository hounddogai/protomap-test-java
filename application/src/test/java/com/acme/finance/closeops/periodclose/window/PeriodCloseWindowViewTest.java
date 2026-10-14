package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseWindow item = PeriodCloseWindows.newPeriodCloseWindow("code-779", "name-96");
        PeriodCloseWindowView view = PeriodCloseWindowViews.toPeriodCloseWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseWindowViews.toPeriodCloseWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
