package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedScheduleBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedScheduleBundle item = CappedScheduleBundles.newCappedScheduleBundle("code-115", "title-391");
        CappedScheduleBundleView view = CappedScheduleBundleViews.toCappedScheduleBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedScheduleBundleViews.toCappedScheduleBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
