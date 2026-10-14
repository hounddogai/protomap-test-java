package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalVendorSpendMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalVendorSpendMilestone item = RegionalVendorSpendMilestones.newRegionalVendorSpendMilestone("code-478", "name-414");
        RegionalVendorSpendMilestoneView view = RegionalVendorSpendMilestoneViews.toRegionalVendorSpendMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalVendorSpendMilestoneViews.toRegionalVendorSpendMilestoneViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
