package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryTemplateReviewTest {
    @Test
    void startsInPlanned() {
        PrimaryTemplateReview item = PrimaryTemplateReviews.newPrimaryTemplateReview("code-169", "label-81");
        assertEquals(PrimaryTemplateReviewStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        PrimaryTemplateReview item = PrimaryTemplateReviews.newPrimaryTemplateReview("code-169", "label-81");
        try {
            item.moveTo(PrimaryTemplateReviewStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryTemplateReviewStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PrimaryTemplateReview item = PrimaryTemplateReviews.newPrimaryTemplateReview("code-169", "label-81");
        item.setStatus(PrimaryTemplateReviewStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryTemplateReviewStatus.PLANNED), "move");
    }
}
