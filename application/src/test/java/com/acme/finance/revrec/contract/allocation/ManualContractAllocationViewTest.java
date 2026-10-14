package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualContractAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualContractAllocation item = ManualContractAllocations.newManualContractAllocation("code-726", "title-620");
        ManualContractAllocationView view = ManualContractAllocationViews.toManualContractAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualContractAllocationViews.toManualContractAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
