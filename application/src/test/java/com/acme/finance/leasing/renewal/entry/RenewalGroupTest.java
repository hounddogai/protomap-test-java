package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalGroupTest {
    @Test
    void startsInCreated() {
        RenewalGroup item = RenewalGroups.newRenewalGroup("code-230", "title-10");
        assertEquals(RenewalGroupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RenewalGroup item = RenewalGroups.newRenewalGroup("code-230", "title-10");
        try {
            item.moveTo(RenewalGroupStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalGroupStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RenewalGroup item = RenewalGroups.newRenewalGroup("code-230", "title-10");
        item.setStatus(RenewalGroupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalGroupStatus.CREATED), "move");
    }
}
