package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolTemplateTest {
    @Test
    void startsInProposed() {
        PoolTemplate item = PoolTemplates.newPoolTemplate("code-485", "label-842");
        assertEquals(PoolTemplateStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PoolTemplate item = PoolTemplates.newPoolTemplate("code-485", "label-842");
        try {
            item.moveTo(PoolTemplateStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolTemplateStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PoolTemplate item = PoolTemplates.newPoolTemplate("code-485", "label-842");
        item.setStatus(PoolTemplateStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolTemplateStatus.PROPOSED), "move");
    }
}
