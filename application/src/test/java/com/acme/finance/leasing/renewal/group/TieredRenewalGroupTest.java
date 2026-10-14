package com.acme.finance.leasing.renewal.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredRenewalGroupTest {
    @Test
    void startsInDraft() {
        TieredRenewalGroup item = TieredRenewalGroups.newTieredRenewalGroup("code-185", "title-414");
        assertEquals(TieredRenewalGroupStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        TieredRenewalGroup item = TieredRenewalGroups.newTieredRenewalGroup("code-185", "title-414");
        try {
            item.moveTo(TieredRenewalGroupStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredRenewalGroupStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TieredRenewalGroup item = TieredRenewalGroups.newTieredRenewalGroup("code-185", "title-414");
        item.setStatus(TieredRenewalGroupStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredRenewalGroupStatus.DRAFT), "move");
    }
}
