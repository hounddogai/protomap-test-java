package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCommitmentRecordTest {
    @Test
    void startsInProposed() {
        ManualCommitmentRecord item = ManualCommitmentRecords.newManualCommitmentRecord("code-947", "label-410");
        assertEquals(ManualCommitmentRecordStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ManualCommitmentRecord item = ManualCommitmentRecords.newManualCommitmentRecord("code-947", "label-410");
        try {
            item.moveTo(ManualCommitmentRecordStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualCommitmentRecordStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ManualCommitmentRecord item = ManualCommitmentRecords.newManualCommitmentRecord("code-947", "label-410");
        item.setStatus(ManualCommitmentRecordStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualCommitmentRecordStatus.PROPOSED), "move");
    }
}
