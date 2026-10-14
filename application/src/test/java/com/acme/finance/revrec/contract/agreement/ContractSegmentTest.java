package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractSegmentTest {
    @Test
    void startsInRequested() {
        ContractSegment item = ContractSegments.newContractSegment("code-805", "label-148");
        assertEquals(ContractSegmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ContractSegment item = ContractSegments.newContractSegment("code-805", "label-148");
        try {
            item.moveTo(ContractSegmentStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractSegmentStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ContractSegment item = ContractSegments.newContractSegment("code-805", "label-148");
        item.setStatus(ContractSegmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractSegmentStatus.REQUESTED), "move");
    }
}
