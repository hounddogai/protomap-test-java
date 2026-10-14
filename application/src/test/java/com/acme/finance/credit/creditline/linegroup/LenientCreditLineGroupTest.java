package com.acme.finance.credit.creditline.linegroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCreditLineGroupTest {
    @Test
    void startsInOpen() {
        LenientCreditLineGroup item = LenientCreditLineGroups.newLenientCreditLineGroup("code-221", "name-625");
        assertEquals(LenientCreditLineGroupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        LenientCreditLineGroup item = LenientCreditLineGroups.newLenientCreditLineGroup("code-221", "name-625");
        try {
            item.moveTo(LenientCreditLineGroupStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientCreditLineGroupStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LenientCreditLineGroup item = LenientCreditLineGroups.newLenientCreditLineGroup("code-221", "name-625");
        item.setStatus(LenientCreditLineGroupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientCreditLineGroupStatus.OPEN), "move");
    }
}
