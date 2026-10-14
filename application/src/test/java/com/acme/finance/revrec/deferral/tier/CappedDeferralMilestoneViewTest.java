package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedDeferralMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedDeferralMilestone item = CappedDeferralMilestones.newCappedDeferralMilestone("code-943", "label-707");
        CappedDeferralMilestoneView view = CappedDeferralMilestoneViews.toCappedDeferralMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedDeferralMilestoneViews.toCappedDeferralMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
