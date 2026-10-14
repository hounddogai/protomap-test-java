package com.acme.finance.fpna.scenario.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioAllocationTest {
    @Test
    void startsInCreated() {
        ScenarioAllocation item = ScenarioAllocations.newScenarioAllocation("code-369", "name-619");
        assertEquals(ScenarioAllocationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ScenarioAllocation item = ScenarioAllocations.newScenarioAllocation("code-369", "name-619");
        try {
            item.moveTo(ScenarioAllocationStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioAllocationStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScenarioAllocation item = ScenarioAllocations.newScenarioAllocation("code-369", "name-619");
        item.setStatus(ScenarioAllocationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioAllocationStatus.CREATED), "move");
    }
}
