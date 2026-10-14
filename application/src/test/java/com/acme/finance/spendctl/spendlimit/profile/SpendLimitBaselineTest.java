package com.acme.finance.spendctl.spendlimit.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitBaselineTest {
    @Test
    void startsInOpen() {
        SpendLimitBaseline item = SpendLimitBaselines.newSpendLimitBaseline("code-653", "name-392");
        assertEquals(SpendLimitBaselineStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        SpendLimitBaseline item = SpendLimitBaselines.newSpendLimitBaseline("code-653", "name-392");
        try {
            item.moveTo(SpendLimitBaselineStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitBaselineStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SpendLimitBaseline item = SpendLimitBaselines.newSpendLimitBaseline("code-653", "name-392");
        item.setStatus(SpendLimitBaselineStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitBaselineStatus.OPEN), "move");
    }
}
