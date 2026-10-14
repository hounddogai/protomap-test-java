package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledFilingLedgerTest {
    @Test
    void startsInProposed() {
        ScheduledFilingLedger item = ScheduledFilingLedgers.newScheduledFilingLedger("code-97", "title-726");
        assertEquals(ScheduledFilingLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        ScheduledFilingLedger item = ScheduledFilingLedgers.newScheduledFilingLedger("code-97", "title-726");
        try {
            item.moveTo(ScheduledFilingLedgerStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledFilingLedgerStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduledFilingLedger item = ScheduledFilingLedgers.newScheduledFilingLedger("code-97", "title-726");
        item.setStatus(ScheduledFilingLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledFilingLedgerStatus.PROPOSED), "move");
    }
}
