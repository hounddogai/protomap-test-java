package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioLedgerTest {
    @Test
    void startsInIdle() {
        ScenarioLedger item = ScenarioLedgers.newScenarioLedger("code-124", "title-374");
        assertEquals(ScenarioLedgerStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ScenarioLedger item = ScenarioLedgers.newScenarioLedger("code-124", "title-374");
        try {
            item.moveTo(ScenarioLedgerStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioLedgerStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScenarioLedger item = ScenarioLedgers.newScenarioLedger("code-124", "title-374");
        item.setStatus(ScenarioLedgerStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioLedgerStatus.IDLE), "move");
    }
}
