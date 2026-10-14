package com.acme.finance.taxops.taxlot.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedTaxLotAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedTaxLotAllocation item = BatchedTaxLotAllocations.newBatchedTaxLotAllocation("code-7", "name-696");
        BatchedTaxLotAllocationView view = BatchedTaxLotAllocationViews.toBatchedTaxLotAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedTaxLotAllocationViews.toBatchedTaxLotAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
