package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanLedgerTest {
    @Test
    void startsInRequested() {
        RegionalHeadcountPlanLedger item = RegionalHeadcountPlanLedgers.newRegionalHeadcountPlanLedger("code-264", "name-736");
        assertEquals(RegionalHeadcountPlanLedgerStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RegionalHeadcountPlanLedger item = RegionalHeadcountPlanLedgers.newRegionalHeadcountPlanLedger("code-264", "name-736");
        try {
            item.moveTo(RegionalHeadcountPlanLedgerStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalHeadcountPlanLedgerStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RegionalHeadcountPlanLedger item = RegionalHeadcountPlanLedgers.newRegionalHeadcountPlanLedger("code-264", "name-736");
        item.setStatus(RegionalHeadcountPlanLedgerStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalHeadcountPlanLedgerStatus.REQUESTED), "move");
    }
}
