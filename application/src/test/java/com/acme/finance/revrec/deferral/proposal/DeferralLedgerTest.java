package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralLedgerTest {
    @Test
    void startsInNew() {
        DeferralLedger item = DeferralLedgers.newDeferralLedger("code-503", "name-415");
        assertEquals(DeferralLedgerStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        DeferralLedger item = DeferralLedgers.newDeferralLedger("code-503", "name-415");
        try {
            item.moveTo(DeferralLedgerStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralLedgerStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DeferralLedger item = DeferralLedgers.newDeferralLedger("code-503", "name-415");
        item.setStatus(DeferralLedgerStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralLedgerStatus.NEW), "move");
    }
}
