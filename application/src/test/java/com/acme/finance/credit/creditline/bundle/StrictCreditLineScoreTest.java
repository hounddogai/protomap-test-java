package com.acme.finance.credit.creditline.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictCreditLineScoreTest {
    @Test
    void startsInCreated() {
        StrictCreditLineScore item = StrictCreditLineScores.newStrictCreditLineScore("code-131", "label-142");
        assertEquals(StrictCreditLineScoreStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        StrictCreditLineScore item = StrictCreditLineScores.newStrictCreditLineScore("code-131", "label-142");
        try {
            item.moveTo(StrictCreditLineScoreStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictCreditLineScoreStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictCreditLineScore item = StrictCreditLineScores.newStrictCreditLineScore("code-131", "label-142");
        item.setStatus(StrictCreditLineScoreStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictCreditLineScoreStatus.CREATED), "move");
    }
}
