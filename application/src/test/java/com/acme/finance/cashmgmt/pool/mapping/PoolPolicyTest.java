package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolPolicyTest {
    @Test
    void startsInNew() {
        PoolPolicy item = PoolPolicies.newPoolPolicy("code-427", "title-413");
        assertEquals(PoolPolicyStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        PoolPolicy item = PoolPolicies.newPoolPolicy("code-427", "title-413");
        try {
            item.moveTo(PoolPolicyStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolPolicyStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PoolPolicy item = PoolPolicies.newPoolPolicy("code-427", "title-413");
        item.setStatus(PoolPolicyStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolPolicyStatus.NEW), "move");
    }
}
