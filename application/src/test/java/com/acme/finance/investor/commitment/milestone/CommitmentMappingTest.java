package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentMappingTest {
    @Test
    void startsInCreated() {
        CommitmentMapping item = CommitmentMappings.newCommitmentMapping("code-384", "label-193");
        assertEquals(CommitmentMappingStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        CommitmentMapping item = CommitmentMappings.newCommitmentMapping("code-384", "label-193");
        try {
            item.moveTo(CommitmentMappingStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentMappingStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CommitmentMapping item = CommitmentMappings.newCommitmentMapping("code-384", "label-193");
        item.setStatus(CommitmentMappingStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentMappingStatus.CREATED), "move");
    }
}
