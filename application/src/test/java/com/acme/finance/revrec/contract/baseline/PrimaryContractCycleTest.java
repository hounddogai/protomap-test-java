package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryContractCycleTest {
    @Test
    void startsInDraft() {
        PrimaryContractCycle item = PrimaryContractCycles.newPrimaryContractCycle("code-213", "title-370");
        assertEquals(PrimaryContractCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        PrimaryContractCycle item = PrimaryContractCycles.newPrimaryContractCycle("code-213", "title-370");
        try {
            item.moveTo(PrimaryContractCycleStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryContractCycleStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PrimaryContractCycle item = PrimaryContractCycles.newPrimaryContractCycle("code-213", "title-370");
        item.setStatus(PrimaryContractCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryContractCycleStatus.DRAFT), "move");
    }
}
