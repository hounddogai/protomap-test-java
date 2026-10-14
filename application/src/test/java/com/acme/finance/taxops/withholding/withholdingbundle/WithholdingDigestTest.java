package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingDigestTest {
    @Test
    void startsInProposed() {
        WithholdingDigest item = WithholdingDigests.newWithholdingDigest("code-882", "title-632");
        assertEquals(WithholdingDigestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        WithholdingDigest item = WithholdingDigests.newWithholdingDigest("code-882", "title-632");
        try {
            item.moveTo(WithholdingDigestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingDigestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        WithholdingDigest item = WithholdingDigests.newWithholdingDigest("code-882", "title-632");
        item.setStatus(WithholdingDigestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingDigestStatus.PROPOSED), "move");
    }
}
