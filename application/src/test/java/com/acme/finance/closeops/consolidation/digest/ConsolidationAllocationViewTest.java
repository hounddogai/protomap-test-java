package com.acme.finance.closeops.consolidation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationAllocation item = ConsolidationAllocations.newConsolidationAllocation("code-125", "title-876");
        ConsolidationAllocationView view = ConsolidationAllocationViews.toConsolidationAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationAllocationViews.toConsolidationAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
