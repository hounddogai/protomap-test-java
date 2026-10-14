package com.acme.finance.revrec.billing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledBillingCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledBillingCheckpoint item = ScheduledBillingCheckpoints.newScheduledBillingCheckpoint("code-251", "label-756");
        ScheduledBillingCheckpointView view = ScheduledBillingCheckpointViews.toScheduledBillingCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledBillingCheckpointViews.toScheduledBillingCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
