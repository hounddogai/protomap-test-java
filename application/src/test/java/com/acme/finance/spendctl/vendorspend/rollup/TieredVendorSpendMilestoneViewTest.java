package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredVendorSpendMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredVendorSpendMilestone item = TieredVendorSpendMilestones.newTieredVendorSpendMilestone("code-95", "label-468");
        TieredVendorSpendMilestoneView view = TieredVendorSpendMilestoneViews.toTieredVendorSpendMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredVendorSpendMilestoneViews.toTieredVendorSpendMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
