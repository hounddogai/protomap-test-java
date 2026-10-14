package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionSegmentTest {
    @Test
    void startsInCreated() {
        ProvisionSegment item = ProvisionSegments.newProvisionSegment("code-870", "title-75");
        assertEquals(ProvisionSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ProvisionSegment item = ProvisionSegments.newProvisionSegment("code-870", "title-75");
        try {
            item.moveTo(ProvisionSegmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionSegmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ProvisionSegment item = ProvisionSegments.newProvisionSegment("code-870", "title-75");
        item.setStatus(ProvisionSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionSegmentStatus.CREATED), "move");
    }
}
