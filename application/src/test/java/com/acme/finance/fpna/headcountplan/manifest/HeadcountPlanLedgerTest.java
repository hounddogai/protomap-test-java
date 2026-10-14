package com.acme.finance.fpna.headcountplan.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanLedgerTest {
    @Test
    void startsInProposed() {
        HeadcountPlanLedger item = HeadcountPlanLedgers.newHeadcountPlanLedger("code-31", "label-287");
        assertEquals(HeadcountPlanLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        HeadcountPlanLedger item = HeadcountPlanLedgers.newHeadcountPlanLedger("code-31", "label-287");
        try {
            item.moveTo(HeadcountPlanLedgerStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanLedgerStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        HeadcountPlanLedger item = HeadcountPlanLedgers.newHeadcountPlanLedger("code-31", "label-287");
        item.setStatus(HeadcountPlanLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanLedgerStatus.PROPOSED), "move");
    }
}
