package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnAllocationTest {
    @Test
    void startsInCreated() {
        TaxReturnAllocation item = TaxReturnAllocations.newTaxReturnAllocation("code-921", "label-312");
        assertEquals(TaxReturnAllocationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        TaxReturnAllocation item = TaxReturnAllocations.newTaxReturnAllocation("code-921", "label-312");
        try {
            item.moveTo(TaxReturnAllocationStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnAllocationStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TaxReturnAllocation item = TaxReturnAllocations.newTaxReturnAllocation("code-921", "label-312");
        item.setStatus(TaxReturnAllocationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnAllocationStatus.CREATED), "move");
    }
}
