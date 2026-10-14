package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotRecordTest {
    @Test
    void startsInProposed() {
        TaxLotRecord item = TaxLotRecords.newTaxLotRecord("code-247", "name-699");
        assertEquals(TaxLotRecordStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        TaxLotRecord item = TaxLotRecords.newTaxLotRecord("code-247", "name-699");
        try {
            item.moveTo(TaxLotRecordStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotRecordStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TaxLotRecord item = TaxLotRecords.newTaxLotRecord("code-247", "name-699");
        item.setStatus(TaxLotRecordStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotRecordStatus.PROPOSED), "move");
    }
}
