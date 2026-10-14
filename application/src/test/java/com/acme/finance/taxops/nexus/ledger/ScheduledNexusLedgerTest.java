package com.acme.finance.taxops.nexus.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledNexusLedgerTest {
    @Test
    void startsInCreated() {
        ScheduledNexusLedger item = ScheduledNexusLedgers.newScheduledNexusLedger("code-798", "label-122");
        assertEquals(ScheduledNexusLedgerStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ScheduledNexusLedger item = ScheduledNexusLedgers.newScheduledNexusLedger("code-798", "label-122");
        try {
            item.moveTo(ScheduledNexusLedgerStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledNexusLedgerStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduledNexusLedger item = ScheduledNexusLedgers.newScheduledNexusLedger("code-798", "label-122");
        item.setStatus(ScheduledNexusLedgerStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledNexusLedgerStatus.CREATED), "move");
    }
}
