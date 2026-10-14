package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPlanVersionRuleTest {
    @Test
    void startsInPlanned() {
        TieredPlanVersionRule item = TieredPlanVersionRules.newTieredPlanVersionRule("code-503", "name-157");
        assertEquals(TieredPlanVersionRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        TieredPlanVersionRule item = TieredPlanVersionRules.newTieredPlanVersionRule("code-503", "name-157");
        try {
            item.moveTo(TieredPlanVersionRuleStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredPlanVersionRuleStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TieredPlanVersionRule item = TieredPlanVersionRules.newTieredPlanVersionRule("code-503", "name-157");
        item.setStatus(TieredPlanVersionRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredPlanVersionRuleStatus.PLANNED), "move");
    }
}
