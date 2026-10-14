package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionAllocation item = ProvisionAllocations.newProvisionAllocation("code-722", "title-953");
        ProvisionAllocationView view = ProvisionAllocationViews.toProvisionAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionAllocationViews.toProvisionAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
