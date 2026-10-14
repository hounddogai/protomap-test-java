package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotDigestTest {
    @Test
    void startsInDraft() {
        TaxLotDigest item = TaxLotDigests.newTaxLotDigest("code-922", "name-553");
        assertEquals(TaxLotDigestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        TaxLotDigest item = TaxLotDigests.newTaxLotDigest("code-922", "name-553");
        try {
            item.moveTo(TaxLotDigestStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotDigestStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TaxLotDigest item = TaxLotDigests.newTaxLotDigest("code-922", "name-553");
        item.setStatus(TaxLotDigestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotDigestStatus.DRAFT), "move");
    }
}
