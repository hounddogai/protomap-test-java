package com.acme.finance.spendctl.vendorspend.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendAllocationTest {
    @Test
    void startsInCreated() {
        VendorSpendAllocation item = VendorSpendAllocations.newVendorSpendAllocation("code-824", "label-388");
        assertEquals(VendorSpendAllocationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        VendorSpendAllocation item = VendorSpendAllocations.newVendorSpendAllocation("code-824", "label-388");
        try {
            item.moveTo(VendorSpendAllocationStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendAllocationStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        VendorSpendAllocation item = VendorSpendAllocations.newVendorSpendAllocation("code-824", "label-388");
        item.setStatus(VendorSpendAllocationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendAllocationStatus.CREATED), "move");
    }
}
