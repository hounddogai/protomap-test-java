package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionLedgerTest {
    @Test
    void startsInProposed() {
        DistributionLedger item = DistributionLedgers.newDistributionLedger("code-434", "label-283");
        assertEquals(DistributionLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        DistributionLedger item = DistributionLedgers.newDistributionLedger("code-434", "label-283");
        try {
            item.moveTo(DistributionLedgerStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionLedgerStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DistributionLedger item = DistributionLedgers.newDistributionLedger("code-434", "label-283");
        item.setStatus(DistributionLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionLedgerStatus.PROPOSED), "move");
    }
}
