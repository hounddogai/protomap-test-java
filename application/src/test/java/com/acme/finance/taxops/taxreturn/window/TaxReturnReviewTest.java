package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnReviewTest {
    @Test
    void startsInCreated() {
        TaxReturnReview item = TaxReturnReviews.newTaxReturnReview("code-635", "name-488");
        assertEquals(TaxReturnReviewStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        TaxReturnReview item = TaxReturnReviews.newTaxReturnReview("code-635", "name-488");
        try {
            item.moveTo(TaxReturnReviewStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnReviewStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TaxReturnReview item = TaxReturnReviews.newTaxReturnReview("code-635", "name-488");
        item.setStatus(TaxReturnReviewStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnReviewStatus.CREATED), "move");
    }
}
