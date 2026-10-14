package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedNavGroupTest {
    @Test
    void startsInProposed() {
        CappedNavGroup item = CappedNavGroups.newCappedNavGroup("code-230", "name-413");
        assertEquals(CappedNavGroupStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CappedNavGroup item = CappedNavGroups.newCappedNavGroup("code-230", "name-413");
        try {
            item.moveTo(CappedNavGroupStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedNavGroupStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CappedNavGroup item = CappedNavGroups.newCappedNavGroup("code-230", "name-413");
        item.setStatus(CappedNavGroupStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedNavGroupStatus.PROPOSED), "move");
    }
}
