package com.acme.finance.regreport.statutoryreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnTargetTest {
    @Test
    void startsInOpen() {
        StatutoryReturnTarget item = StatutoryReturnTargets.newStatutoryReturnTarget("code-642", "title-587");
        assertEquals(StatutoryReturnTargetStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        StatutoryReturnTarget item = StatutoryReturnTargets.newStatutoryReturnTarget("code-642", "title-587");
        try {
            item.moveTo(StatutoryReturnTargetStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnTargetStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StatutoryReturnTarget item = StatutoryReturnTargets.newStatutoryReturnTarget("code-642", "title-587");
        item.setStatus(StatutoryReturnTargetStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnTargetStatus.OPEN), "move");
    }
}
