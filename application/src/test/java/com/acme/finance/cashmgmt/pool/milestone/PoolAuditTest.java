package com.acme.finance.cashmgmt.pool.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolAuditTest {
    @Test
    void startsInCreated() {
        PoolAudit item = PoolAudits.newPoolAudit("code-522", "label-427");
        assertEquals(PoolAuditStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PoolAudit item = PoolAudits.newPoolAudit("code-522", "label-427");
        try {
            item.moveTo(PoolAuditStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolAuditStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PoolAudit item = PoolAudits.newPoolAudit("code-522", "label-427");
        item.setStatus(PoolAuditStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolAuditStatus.CREATED), "move");
    }
}
