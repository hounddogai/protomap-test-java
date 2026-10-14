package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedCommitmentMappingTest {
    @Test
    void startsInPlanned() {
        CappedCommitmentMapping item = CappedCommitmentMappings.newCappedCommitmentMapping("code-507", "name-100");
        assertEquals(CappedCommitmentMappingStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        CappedCommitmentMapping item = CappedCommitmentMappings.newCappedCommitmentMapping("code-507", "name-100");
        try {
            item.moveTo(CappedCommitmentMappingStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedCommitmentMappingStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CappedCommitmentMapping item = CappedCommitmentMappings.newCappedCommitmentMapping("code-507", "name-100");
        item.setStatus(CappedCommitmentMappingStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedCommitmentMappingStatus.PLANNED), "move");
    }
}
