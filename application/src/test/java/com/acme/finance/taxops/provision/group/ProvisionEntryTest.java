package com.acme.finance.taxops.provision.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionEntryTest {
    @Test
    void startsInDraft() {
        ProvisionEntry item = ProvisionEntries.newProvisionEntry("code-42", "title-624");
        assertEquals(ProvisionEntryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        ProvisionEntry item = ProvisionEntries.newProvisionEntry("code-42", "title-624");
        try {
            item.moveTo(ProvisionEntryStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionEntryStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ProvisionEntry item = ProvisionEntries.newProvisionEntry("code-42", "title-624");
        item.setStatus(ProvisionEntryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionEntryStatus.DRAFT), "move");
    }
}
