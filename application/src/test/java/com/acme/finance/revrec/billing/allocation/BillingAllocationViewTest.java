package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingAllocation item = BillingAllocations.newBillingAllocation("code-890", "title-203");
        BillingAllocationView view = BillingAllocationViews.toBillingAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingAllocationViews.toBillingAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
