package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPoolOverrideTest {
    @Test
    void startsInProposed() {
        StrictPoolOverride item = StrictPoolOverrides.newStrictPoolOverride("code-249", "title-519");
        assertEquals(StrictPoolOverrideStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        StrictPoolOverride item = StrictPoolOverrides.newStrictPoolOverride("code-249", "title-519");
        try {
            item.moveTo(StrictPoolOverrideStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictPoolOverrideStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StrictPoolOverride item = StrictPoolOverrides.newStrictPoolOverride("code-249", "title-519");
        item.setStatus(StrictPoolOverrideStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictPoolOverrideStatus.PROPOSED), "move");
    }
}
