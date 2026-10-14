package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDriverLedgerTest {
    @Test
    void startsInProposed() {
        GlobalDriverLedger item = GlobalDriverLedgers.newGlobalDriverLedger("code-358", "title-600");
        assertEquals(GlobalDriverLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        GlobalDriverLedger item = GlobalDriverLedgers.newGlobalDriverLedger("code-358", "title-600");
        try {
            item.moveTo(GlobalDriverLedgerStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalDriverLedgerStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalDriverLedger item = GlobalDriverLedgers.newGlobalDriverLedger("code-358", "title-600");
        item.setStatus(GlobalDriverLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalDriverLedgerStatus.PROPOSED), "move");
    }
}
