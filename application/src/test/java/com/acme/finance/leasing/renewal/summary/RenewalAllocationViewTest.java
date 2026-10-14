package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalAllocation item = RenewalAllocations.newRenewalAllocation("code-601", "title-961");
        RenewalAllocationView view = RenewalAllocationViews.toRenewalAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalAllocationViews.toRenewalAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
