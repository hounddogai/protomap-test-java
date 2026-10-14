package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictNavPolicyTest {
    @Test
    void startsInProposed() {
        StrictNavPolicy item = StrictNavPolicies.newStrictNavPolicy("code-9", "name-62");
        assertEquals(StrictNavPolicyStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        StrictNavPolicy item = StrictNavPolicies.newStrictNavPolicy("code-9", "name-62");
        try {
            item.moveTo(StrictNavPolicyStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictNavPolicyStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StrictNavPolicy item = StrictNavPolicies.newStrictNavPolicy("code-9", "name-62");
        item.setStatus(StrictNavPolicyStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictNavPolicyStatus.PROPOSED), "move");
    }
}
