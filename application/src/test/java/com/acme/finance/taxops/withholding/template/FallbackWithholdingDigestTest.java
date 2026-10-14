package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackWithholdingDigestTest {
    @Test
    void startsInPlanned() {
        FallbackWithholdingDigest item = FallbackWithholdingDigests.newFallbackWithholdingDigest("code-207", "name-812");
        assertEquals(FallbackWithholdingDigestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        FallbackWithholdingDigest item = FallbackWithholdingDigests.newFallbackWithholdingDigest("code-207", "name-812");
        try {
            item.moveTo(FallbackWithholdingDigestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackWithholdingDigestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FallbackWithholdingDigest item = FallbackWithholdingDigests.newFallbackWithholdingDigest("code-207", "name-812");
        item.setStatus(FallbackWithholdingDigestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackWithholdingDigestStatus.PLANNED), "move");
    }
}
