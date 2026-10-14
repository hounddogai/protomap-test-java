package com.acme.finance.cashmgmt.pool.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolBaselineTest {
    @Test
    void startsInProposed() {
        PoolBaseline item = PoolBaselines.newPoolBaseline("code-273", "label-474");
        assertEquals(PoolBaselineStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        PoolBaseline item = PoolBaselines.newPoolBaseline("code-273", "label-474");
        try {
            item.moveTo(PoolBaselineStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolBaselineStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PoolBaseline item = PoolBaselines.newPoolBaseline("code-273", "label-474");
        item.setStatus(PoolBaselineStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolBaselineStatus.PROPOSED), "move");
    }
}
