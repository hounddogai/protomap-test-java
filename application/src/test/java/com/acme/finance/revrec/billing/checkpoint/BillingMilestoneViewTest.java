package com.acme.finance.revrec.billing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingMilestone item = BillingMilestones.newBillingMilestone("code-587", "label-872");
        BillingMilestoneView view = BillingMilestoneViews.toBillingMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingMilestoneViews.toBillingMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
