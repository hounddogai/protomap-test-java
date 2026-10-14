package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultNexusBatchTest {
    @Test
    void startsInCreated() {
        DefaultNexusBatch item = DefaultNexusBatches.newDefaultNexusBatch("code-603", "label-643");
        assertEquals(DefaultNexusBatchStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        DefaultNexusBatch item = DefaultNexusBatches.newDefaultNexusBatch("code-603", "label-643");
        try {
            item.moveTo(DefaultNexusBatchStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultNexusBatchStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultNexusBatch item = DefaultNexusBatches.newDefaultNexusBatch("code-603", "label-643");
        item.setStatus(DefaultNexusBatchStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultNexusBatchStatus.CREATED), "move");
    }
}
