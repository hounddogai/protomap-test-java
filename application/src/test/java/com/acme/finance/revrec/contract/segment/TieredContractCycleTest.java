package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredContractCycleTest {
    @Test
    void startsInOpen() {
        TieredContractCycle item = TieredContractCycles.newTieredContractCycle("code-761", "label-883");
        assertEquals(TieredContractCycleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        TieredContractCycle item = TieredContractCycles.newTieredContractCycle("code-761", "label-883");
        try {
            item.moveTo(TieredContractCycleStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredContractCycleStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TieredContractCycle item = TieredContractCycles.newTieredContractCycle("code-761", "label-883");
        item.setStatus(TieredContractCycleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredContractCycleStatus.OPEN), "move");
    }
}
