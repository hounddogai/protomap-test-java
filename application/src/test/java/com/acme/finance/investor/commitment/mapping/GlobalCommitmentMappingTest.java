package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCommitmentMappingTest {
    @Test
    void startsInCreated() {
        GlobalCommitmentMapping item = GlobalCommitmentMappings.newGlobalCommitmentMapping("code-266", "title-580");
        assertEquals(GlobalCommitmentMappingStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        GlobalCommitmentMapping item = GlobalCommitmentMappings.newGlobalCommitmentMapping("code-266", "title-580");
        try {
            item.moveTo(GlobalCommitmentMappingStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalCommitmentMappingStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalCommitmentMapping item = GlobalCommitmentMappings.newGlobalCommitmentMapping("code-266", "title-580");
        item.setStatus(GlobalCommitmentMappingStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalCommitmentMappingStatus.CREATED), "move");
    }
}
