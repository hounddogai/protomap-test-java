package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingBundleTest {
    @Test
    void startsInCreated() {
        RatingBundle item = RatingBundles.newRatingBundle("code-75", "name-39");
        assertEquals(RatingBundleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RatingBundle item = RatingBundles.newRatingBundle("code-75", "name-39");
        try {
            item.moveTo(RatingBundleStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingBundleStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RatingBundle item = RatingBundles.newRatingBundle("code-75", "name-39");
        item.setStatus(RatingBundleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingBundleStatus.CREATED), "move");
    }
}
