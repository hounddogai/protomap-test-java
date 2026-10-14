package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingCovenantBaselineTest {
    @Test
    void startsInCreated() {
        RollingCovenantBaseline item = RollingCovenantBaselines.newRollingCovenantBaseline("code-246", "title-49");
        assertEquals(RollingCovenantBaselineStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RollingCovenantBaseline item = RollingCovenantBaselines.newRollingCovenantBaseline("code-246", "title-49");
        try {
            item.moveTo(RollingCovenantBaselineStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingCovenantBaselineStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingCovenantBaseline item = RollingCovenantBaselines.newRollingCovenantBaseline("code-246", "title-49");
        item.setStatus(RollingCovenantBaselineStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingCovenantBaselineStatus.CREATED), "move");
    }
}
