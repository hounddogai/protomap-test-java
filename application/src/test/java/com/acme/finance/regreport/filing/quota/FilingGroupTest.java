package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingGroupTest {
    @Test
    void startsInProposed() {
        FilingGroup item = FilingGroups.newFilingGroup("code-210", "title-495");
        assertEquals(FilingGroupStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        FilingGroup item = FilingGroups.newFilingGroup("code-210", "title-495");
        try {
            item.moveTo(FilingGroupStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingGroupStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FilingGroup item = FilingGroups.newFilingGroup("code-210", "title-495");
        item.setStatus(FilingGroupStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingGroupStatus.PROPOSED), "move");
    }
}
