package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleTier item = ScheduleTiers.newScheduleTier("code-135", "name-422");
        ScheduleTierView view = ScheduleTierViews.toScheduleTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleTierViews.toScheduleTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
