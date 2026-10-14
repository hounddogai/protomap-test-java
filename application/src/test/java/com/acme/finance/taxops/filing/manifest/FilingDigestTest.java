package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingDigestTest {
    @Test
    void startsInProposed() {
        FilingDigest item = FilingDigests.newFilingDigest("code-172", "label-678");
        assertEquals(FilingDigestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FilingDigest item = FilingDigests.newFilingDigest("code-172", "label-678");
        try {
            item.moveTo(FilingDigestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingDigestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FilingDigest item = FilingDigests.newFilingDigest("code-172", "label-678");
        item.setStatus(FilingDigestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingDigestStatus.PROPOSED), "move");
    }
}
