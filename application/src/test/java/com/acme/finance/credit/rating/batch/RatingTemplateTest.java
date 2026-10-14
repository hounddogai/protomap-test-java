package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingTemplateTest {
    @Test
    void startsInCreated() {
        RatingTemplate item = RatingTemplates.newRatingTemplate("code-176", "title-213");
        assertEquals(RatingTemplateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RatingTemplate item = RatingTemplates.newRatingTemplate("code-176", "title-213");
        try {
            item.moveTo(RatingTemplateStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingTemplateStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RatingTemplate item = RatingTemplates.newRatingTemplate("code-176", "title-213");
        item.setStatus(RatingTemplateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingTemplateStatus.CREATED), "move");
    }
}
