package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionReviewTest {
    @Test
    void startsInCreated() {
        ProvisionReview item = ProvisionReviews.newProvisionReview("code-984", "title-301");
        assertEquals(ProvisionReviewStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ProvisionReview item = ProvisionReviews.newProvisionReview("code-984", "title-301");
        try {
            item.moveTo(ProvisionReviewStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionReviewStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ProvisionReview item = ProvisionReviews.newProvisionReview("code-984", "title-301");
        item.setStatus(ProvisionReviewStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionReviewStatus.CREATED), "move");
    }
}
