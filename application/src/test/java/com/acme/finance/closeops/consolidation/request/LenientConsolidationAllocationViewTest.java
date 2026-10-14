package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientConsolidationAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientConsolidationAllocation item = LenientConsolidationAllocations.newLenientConsolidationAllocation("code-822", "name-99");
        LenientConsolidationAllocationView view = LenientConsolidationAllocationViews.toLenientConsolidationAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientConsolidationAllocationViews.toLenientConsolidationAllocationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
