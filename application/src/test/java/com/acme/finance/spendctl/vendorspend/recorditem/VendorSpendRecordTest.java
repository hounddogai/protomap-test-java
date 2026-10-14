package com.acme.finance.spendctl.vendorspend.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendRecordTest {
    @Test
    void startsInProposed() {
        VendorSpendRecord item = VendorSpendRecords.newVendorSpendRecord("code-180", "title-661");
        assertEquals(VendorSpendRecordStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        VendorSpendRecord item = VendorSpendRecords.newVendorSpendRecord("code-180", "title-661");
        try {
            item.moveTo(VendorSpendRecordStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendRecordStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        VendorSpendRecord item = VendorSpendRecords.newVendorSpendRecord("code-180", "title-661");
        item.setStatus(VendorSpendRecordStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendRecordStatus.PROPOSED), "move");
    }
}
