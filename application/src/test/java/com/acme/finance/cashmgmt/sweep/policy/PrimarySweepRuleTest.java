package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySweepRuleTest {
    @Test
    void startsInRequested() {
        PrimarySweepRule item = PrimarySweepRules.newPrimarySweepRule("code-221", "name-901");
        assertEquals(PrimarySweepRuleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PrimarySweepRule item = PrimarySweepRules.newPrimarySweepRule("code-221", "name-901");
        try {
            item.moveTo(PrimarySweepRuleStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimarySweepRuleStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimarySweepRule item = PrimarySweepRules.newPrimarySweepRule("code-221", "name-901");
        item.setStatus(PrimarySweepRuleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimarySweepRuleStatus.REQUESTED), "move");
    }
}
