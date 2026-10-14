package com.acme.finance.spendctl.vendorspend.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedVendorSpendSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedVendorSpendSummary item = CappedVendorSpendSummaries.newCappedVendorSpendSummary("code-711", "name-754");
        CappedVendorSpendSummaryView view = CappedVendorSpendSummaryViews.toCappedVendorSpendSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedVendorSpendSummaryViews.toCappedVendorSpendSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
