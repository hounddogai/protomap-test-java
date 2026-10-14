package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalRollupTest {
    @Test
    void startsInOpen() {
        RenewalRollup item = RenewalRollups.newRenewalRollup("code-428", "name-916");
        assertEquals(RenewalRollupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        RenewalRollup item = RenewalRollups.newRenewalRollup("code-428", "name-916");
        try {
            item.moveTo(RenewalRollupStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalRollupStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RenewalRollup item = RenewalRollups.newRenewalRollup("code-428", "name-916");
        item.setStatus(RenewalRollupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalRollupStatus.OPEN), "move");
    }
}
