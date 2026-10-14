package com.acme.finance.credit.rating.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingTierTest {
    @Test
    void startsInCreated() {
        RatingTier item = RatingTiers.newRatingTier("code-285", "name-164");
        assertEquals(RatingTierStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RatingTier item = RatingTiers.newRatingTier("code-285", "name-164");
        try {
            item.moveTo(RatingTierStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingTierStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RatingTier item = RatingTiers.newRatingTier("code-285", "name-164");
        item.setStatus(RatingTierStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingTierStatus.CREATED), "move");
    }
}
