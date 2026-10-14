package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledBillingThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledBillingThreshold item = ScheduledBillingThresholds.newScheduledBillingThreshold("code-861", "title-472");
        ScheduledBillingThresholdView view = ScheduledBillingThresholdViews.toScheduledBillingThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledBillingThresholdViews.toScheduledBillingThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
