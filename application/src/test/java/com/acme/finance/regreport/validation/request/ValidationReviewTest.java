package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationReviewTest {
    @Test
    void startsInProposed() {
        ValidationReview item = ValidationReviews.newValidationReview("code-190", "name-226");
        assertEquals(ValidationReviewStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ValidationReview item = ValidationReviews.newValidationReview("code-190", "name-226");
        try {
            item.moveTo(ValidationReviewStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationReviewStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ValidationReview item = ValidationReviews.newValidationReview("code-190", "name-226");
        item.setStatus(ValidationReviewStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationReviewStatus.PROPOSED), "move");
    }
}
