package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledRenewalRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledRenewalRollup item = ScheduledRenewalRollups.newScheduledRenewalRollup("code-473", "label-318");
        ScheduledRenewalRollupView view = ScheduledRenewalRollupViews.toScheduledRenewalRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledRenewalRollupViews.toScheduledRenewalRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
