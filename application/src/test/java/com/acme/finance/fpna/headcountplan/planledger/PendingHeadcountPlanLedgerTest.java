package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingHeadcountPlanLedgerTest {
    @Test
    void startsInOpen() {
        PendingHeadcountPlanLedger item = PendingHeadcountPlanLedgers.newPendingHeadcountPlanLedger("code-263", "title-858");
        assertEquals(PendingHeadcountPlanLedgerStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        PendingHeadcountPlanLedger item = PendingHeadcountPlanLedgers.newPendingHeadcountPlanLedger("code-263", "title-858");
        try {
            item.moveTo(PendingHeadcountPlanLedgerStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingHeadcountPlanLedgerStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PendingHeadcountPlanLedger item = PendingHeadcountPlanLedgers.newPendingHeadcountPlanLedger("code-263", "title-858");
        item.setStatus(PendingHeadcountPlanLedgerStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingHeadcountPlanLedgerStatus.OPEN), "move");
    }
}
