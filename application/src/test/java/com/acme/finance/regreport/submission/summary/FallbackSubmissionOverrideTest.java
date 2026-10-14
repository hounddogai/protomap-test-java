package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackSubmissionOverrideTest {
    @Test
    void startsInRequested() {
        FallbackSubmissionOverride item = FallbackSubmissionOverrides.newFallbackSubmissionOverride("code-282", "name-731");
        assertEquals(FallbackSubmissionOverrideStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        FallbackSubmissionOverride item = FallbackSubmissionOverrides.newFallbackSubmissionOverride("code-282", "name-731");
        try {
            item.moveTo(FallbackSubmissionOverrideStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackSubmissionOverrideStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FallbackSubmissionOverride item = FallbackSubmissionOverrides.newFallbackSubmissionOverride("code-282", "name-731");
        item.setStatus(FallbackSubmissionOverrideStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackSubmissionOverrideStatus.REQUESTED), "move");
    }
}
