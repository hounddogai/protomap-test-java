package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalProvisionReviewTest {
    @Test
    void startsInDraft() {
        RegionalProvisionReview item = RegionalProvisionReviews.newRegionalProvisionReview("code-333", "label-328");
        assertEquals(RegionalProvisionReviewStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        RegionalProvisionReview item = RegionalProvisionReviews.newRegionalProvisionReview("code-333", "label-328");
        try {
            item.moveTo(RegionalProvisionReviewStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalProvisionReviewStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalProvisionReview item = RegionalProvisionReviews.newRegionalProvisionReview("code-333", "label-328");
        item.setStatus(RegionalProvisionReviewStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalProvisionReviewStatus.DRAFT), "move");
    }
}
