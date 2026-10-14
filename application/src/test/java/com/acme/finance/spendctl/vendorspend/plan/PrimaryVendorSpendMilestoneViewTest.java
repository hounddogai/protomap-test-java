package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryVendorSpendMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryVendorSpendMilestone item = PrimaryVendorSpendMilestones.newPrimaryVendorSpendMilestone("code-904", "label-507");
        PrimaryVendorSpendMilestoneView view = PrimaryVendorSpendMilestoneViews.toPrimaryVendorSpendMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryVendorSpendMilestoneViews.toPrimaryVendorSpendMilestoneViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
