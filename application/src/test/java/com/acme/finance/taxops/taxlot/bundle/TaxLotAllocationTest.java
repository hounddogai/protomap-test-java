package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotAllocationTest {
    @Test
    void startsInCreated() {
        TaxLotAllocation item = TaxLotAllocations.newTaxLotAllocation("code-966", "name-279");
        assertEquals(TaxLotAllocationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        TaxLotAllocation item = TaxLotAllocations.newTaxLotAllocation("code-966", "name-279");
        try {
            item.moveTo(TaxLotAllocationStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotAllocationStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TaxLotAllocation item = TaxLotAllocations.newTaxLotAllocation("code-966", "name-279");
        item.setStatus(TaxLotAllocationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotAllocationStatus.CREATED), "move");
    }
}
