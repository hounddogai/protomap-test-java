package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultVendorSpendGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultVendorSpendGroup item = DefaultVendorSpendGroups.newDefaultVendorSpendGroup("code-909", "name-748");
        DefaultVendorSpendGroupView view = DefaultVendorSpendGroupViews.toDefaultVendorSpendGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultVendorSpendGroupViews.toDefaultVendorSpendGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
