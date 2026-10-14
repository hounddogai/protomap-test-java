package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateReviewTest {
    @Test
    void startsInProposed() {
        TemplateReview item = TemplateReviews.newTemplateReview("code-71", "name-34");
        assertEquals(TemplateReviewStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        TemplateReview item = TemplateReviews.newTemplateReview("code-71", "name-34");
        try {
            item.moveTo(TemplateReviewStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateReviewStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TemplateReview item = TemplateReviews.newTemplateReview("code-71", "name-34");
        item.setStatus(TemplateReviewStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateReviewStatus.PROPOSED), "move");
    }
}
