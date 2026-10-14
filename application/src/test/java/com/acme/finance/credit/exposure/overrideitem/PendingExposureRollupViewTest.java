package com.acme.finance.credit.exposure.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingExposureRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingExposureRollup item = PendingExposureRollups.newPendingExposureRollup("code-919", "label-219");
        PendingExposureRollupView view = PendingExposureRollupViews.toPendingExposureRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingExposureRollupViews.toPendingExposureRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
