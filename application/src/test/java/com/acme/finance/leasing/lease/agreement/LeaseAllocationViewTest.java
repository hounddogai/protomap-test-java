package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseAllocation item = LeaseAllocations.newLeaseAllocation("code-742", "label-571");
        LeaseAllocationView view = LeaseAllocationViews.toLeaseAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseAllocationViews.toLeaseAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
