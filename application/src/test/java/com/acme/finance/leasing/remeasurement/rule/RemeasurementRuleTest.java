package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementRuleTest {
    @Test
    void startsInNew() {
        RemeasurementRule item = RemeasurementRules.newRemeasurementRule("code-411", "title-518");
        assertEquals(RemeasurementRuleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        RemeasurementRule item = RemeasurementRules.newRemeasurementRule("code-411", "title-518");
        try {
            item.moveTo(RemeasurementRuleStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementRuleStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RemeasurementRule item = RemeasurementRules.newRemeasurementRule("code-411", "title-518");
        item.setStatus(RemeasurementRuleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementRuleStatus.NEW), "move");
    }
}
