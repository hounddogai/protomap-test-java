package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryBillingDigestTest {
    @Test
    void startsInOpen() {
        PrimaryBillingDigest item = PrimaryBillingDigests.newPrimaryBillingDigest("code-368", "title-611");
        assertEquals(PrimaryBillingDigestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PrimaryBillingDigest item = PrimaryBillingDigests.newPrimaryBillingDigest("code-368", "title-611");
        try {
            item.moveTo(PrimaryBillingDigestStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryBillingDigestStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PrimaryBillingDigest item = PrimaryBillingDigests.newPrimaryBillingDigest("code-368", "title-611");
        item.setStatus(PrimaryBillingDigestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryBillingDigestStatus.OPEN), "move");
    }
}
