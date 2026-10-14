package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAttestationSegmentTest {
    @Test
    void startsInDraft() {
        ManualAttestationSegment item = ManualAttestationSegments.newManualAttestationSegment("code-254", "title-162");
        assertEquals(ManualAttestationSegmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ManualAttestationSegment item = ManualAttestationSegments.newManualAttestationSegment("code-254", "title-162");
        try {
            item.moveTo(ManualAttestationSegmentStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualAttestationSegmentStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ManualAttestationSegment item = ManualAttestationSegments.newManualAttestationSegment("code-254", "title-162");
        item.setStatus(ManualAttestationSegmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualAttestationSegmentStatus.DRAFT), "move");
    }
}
