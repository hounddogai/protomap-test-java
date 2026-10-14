package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalThreshold item = RenewalThresholds.newRenewalThreshold("code-840", "title-381");
        RenewalThresholdView view = RenewalThresholdViews.toRenewalThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalThresholdViews.toRenewalThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
