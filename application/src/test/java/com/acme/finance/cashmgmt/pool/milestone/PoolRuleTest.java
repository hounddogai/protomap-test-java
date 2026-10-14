package com.acme.finance.cashmgmt.pool.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolRuleTest {
    @Test
    void startsInRequested() {
        PoolRule item = PoolRules.newPoolRule("code-414", "label-173");
        assertEquals(PoolRuleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PoolRule item = PoolRules.newPoolRule("code-414", "label-173");
        try {
            item.moveTo(PoolRuleStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolRuleStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PoolRule item = PoolRules.newPoolRule("code-414", "label-173");
        item.setStatus(PoolRuleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolRuleStatus.REQUESTED), "move");
    }
}
