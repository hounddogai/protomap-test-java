package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalNexusLedgerTest {
    @Test
    void startsInNew() {
        GlobalNexusLedger item = GlobalNexusLedgers.newGlobalNexusLedger("code-312", "title-185");
        assertEquals(GlobalNexusLedgerStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        GlobalNexusLedger item = GlobalNexusLedgers.newGlobalNexusLedger("code-312", "title-185");
        try {
            item.moveTo(GlobalNexusLedgerStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalNexusLedgerStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        GlobalNexusLedger item = GlobalNexusLedgers.newGlobalNexusLedger("code-312", "title-185");
        item.setStatus(GlobalNexusLedgerStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalNexusLedgerStatus.NEW), "move");
    }
}
