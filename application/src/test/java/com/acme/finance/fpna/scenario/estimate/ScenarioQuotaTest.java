package com.acme.finance.fpna.scenario.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioQuotaTest {
    @Test
    void startsInIdle() {
        ScenarioQuota item = ScenarioQuotas.newScenarioQuota("code-4", "name-156");
        assertEquals(ScenarioQuotaStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ScenarioQuota item = ScenarioQuotas.newScenarioQuota("code-4", "name-156");
        try {
            item.moveTo(ScenarioQuotaStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioQuotaStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScenarioQuota item = ScenarioQuotas.newScenarioQuota("code-4", "name-156");
        item.setStatus(ScenarioQuotaStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioQuotaStatus.IDLE), "move");
    }
}
