package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementNotice item = RemeasurementNotices.newRemeasurementNotice("code-485", "name-562");
        RemeasurementNoticeView view = RemeasurementNoticeViews.toRemeasurementNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementNoticeViews.toRemeasurementNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
